package defpackage;

import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.os.Build;
import j$.util.Objects;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class cu4 implements m74 {
    public static final tk4 d = new tk4((byte) 20);
    public final UUID a;
    public final MediaDrm b;
    public int c;

    public cu4(UUID uuid) {
        UUID uuid2;
        uuid.getClass();
        a7i.e("Use C.CLEARKEY_UUID instead", !w61.c.equals(uuid));
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(w61.d)) ? uuid : uuid2);
        this.b = mediaDrm;
        this.c = 1;
        if (w61.e.equals(uuid)) {
            HashSet hashSet = xw6.a;
            if ("ASUS_Z00AD".equals(Build.MODEL)) {
                mediaDrm.setPropertyString("securityLevel", "L3");
            }
        }
    }

    @Override
    public final defpackage.k74 A0(byte[] r18, java.util.List r19, int r20, java.util.HashMap r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu4.A0(byte[], java.util.List, int, java.util.HashMap):k74");
    }

    @Override
    public final int I0() {
        return 2;
    }

    @Override
    public final void K0(byte[] bArr, sl8 sl8Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                rz.z(this.b, bArr, sl8Var);
            } catch (UnsupportedOperationException unused) {
                log.g("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override
    public final void L(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override
    public final void T(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override
    public final void V(final b93 b93Var) {
        this.b.setOnEventListener(new MediaDrm.OnEventListener(this) {
            @Override
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                c1 c1Var = ((sb3) b93Var.a).Q;
                c1Var.getClass();
                c1Var.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override
    public final boolean V0(String str, byte[] bArr) {
        MediaCrypto mediaCrypto;
        UUID uuid;
        boolean equals;
        int i = Build.VERSION.SDK_INT;
        UUID uuid2 = this.a;
        if (i >= 31) {
            boolean equals2 = uuid2.equals(w61.e);
            MediaDrm mediaDrm = this.b;
            if (equals2) {
                if (i < 37) {
                    String propertyString = mediaDrm.getPropertyString("version");
                    if (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) {
                        equals = false;
                    }
                }
                equals = true;
            } else {
                equals = uuid2.equals(w61.d);
            }
            if (equals) {
                return rz.s(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                if (i < 27 && Objects.equals(uuid2, w61.d)) {
                    uuid = w61.c;
                } else {
                    uuid = uuid2;
                }
                mediaCrypto = new MediaCrypto(uuid, bArr);
            } catch (Throwable th) {
                th = th;
            }
        } catch (MediaCryptoException unused) {
        }
        try {
            boolean requiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
            mediaCrypto.release();
            return requiresSecureDecoderComponent;
        } catch (MediaCryptoException unused2) {
            mediaCrypto2 = mediaCrypto;
            boolean z = !uuid2.equals(w61.d);
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
            mediaCrypto2 = mediaCrypto;
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            throw th;
        }
    }

    @Override
    public final byte[] Z(byte[] bArr, byte[] bArr2) {
        if (w61.d.equals(this.a) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(pjf.t(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(StandardCharsets.UTF_8);
            } catch (JSONException e) {
                log.e("ClearKeyUtil", "Failed to adjust response data: ".concat(pjf.t(bArr2)), e);
            }
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override
    public final Map d(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override
    public final l74 e() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new l74(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override
    public final void n0(byte[] bArr) {
        this.b.provideProvisionResponse(bArr);
    }

    @Override
    public final au4 r(byte[] bArr) {
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i < 27 && Objects.equals(uuid, w61.d)) {
            uuid = w61.c;
        }
        return new au4(uuid, bArr);
    }

    @Override
    public final synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    @Override
    public final byte[] v() {
        return this.b.openSession();
    }
}
