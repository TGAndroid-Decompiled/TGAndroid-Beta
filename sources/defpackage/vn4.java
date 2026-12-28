package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class vn4 implements w7f {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public vn4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, fce fceVar, fd5 fd5Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = fceVar;
        this.h = fd5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        ayc aycVar;
        ao0 ao0Var;
        String str2;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                d43 d43Var = (d43) this.f;
                Context context = (Context) this.g;
                vm6 vm6Var = (vm6) this.h;
                int i = this.b;
                n5d n5dVar = (n5d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (n5dVar != null && tL_error == null) {
                        try {
                            str = hx0.x(new JSONArray().put(hx0.y("protocol", "openid4vp-v1-unsigned", "data", hx0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", n5dVar.nonce, "dcql_query", hx0.x(new JSONArray().put(new JSONObject(n5dVar.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            return;
                        }
                        u05 u05Var = new u05(str);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(u05Var);
                        s05 s05Var = new s05(mn2.k(arrayList), false);
                        CancellationSignal cancellationSignal = new CancellationSignal();
                        runnableArr[0] = new zk4(cancellationSignal, (byte) 6);
                        if (cancellationToken.isCancellationRequested()) {
                            cancellationSignal.cancel();
                            return;
                        } else {
                            d43Var.d(context, s05Var, cancellationSignal, new lc((byte) 0), new wn4(cancellationToken, taskCompletionSource, vm6Var, i, runnableArr));
                            return;
                        }
                    }
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error));
                    return;
                }
                return;
            default:
                int i2 = this.b;
                c cVar = (c) this.c;
                String str3 = (String) this.d;
                byte[] bArr = (byte[]) this.e;
                byte[] bArr2 = (byte[]) this.f;
                fce fceVar = (fce) this.g;
                fd5 fd5Var = (fd5) this.h;
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (ezcVar != null) {
                    zsc zscVar = ezcVar.update;
                    if (zscVar instanceof ayc) {
                        aycVar = (ayc) zscVar;
                    } else {
                        aycVar = null;
                    }
                    ArrayList<zsc> arrayList2 = ezcVar.updates;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        zsc zscVar2 = arrayList2.get(i3);
                        i3++;
                        zsc zscVar3 = zscVar2;
                        if (zscVar3 instanceof ayc) {
                            aycVar = (ayc) zscVar3;
                        }
                    }
                    Utilities.d.b(new gg(i2, ezcVar, (byte) 2));
                } else {
                    aycVar = null;
                }
                if (tL_error2 != null && "WALLET_KEY_MISMATCH".equals(tL_error2.text)) {
                    cVar.O();
                }
                byte b = 1;
                if (aycVar != null && !TextUtils.isEmpty(aycVar.msg_hash)) {
                    ?? tLObject = new TLObject();
                    ?? tLObject2 = new TLObject();
                    tLObject2.address = str3;
                    tLObject2.balance = cVar.C();
                    if (bArr2 != null) {
                        tLObject2.public_key = bArr;
                        tLObject2.state_init = bArr2;
                    }
                    tLObject.wallet = tLObject2;
                    String str4 = aycVar.msg_hash;
                    byte[] bArr3 = fceVar.data_normal;
                    try {
                        ByteBuffer wrap = ByteBuffer.wrap(bArr3);
                        if (wrap.getInt() == -1242653582) {
                            byte b2 = wrap.get();
                            int i4 = b2 & 7;
                            int i5 = wrap.get() & 255;
                            if (i4 >= 1) {
                                int i6 = 4;
                                if (i4 <= 4 && i5 >= 1) {
                                    char c = '\b';
                                    if (i5 <= 8) {
                                        int d = (int) m2i.d(i4, wrap);
                                        long d2 = m2i.d(i4, wrap);
                                        m2i.d(i4, wrap);
                                        m2i.d(i5, wrap);
                                        if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                            int d3 = (int) m2i.d(i4, wrap);
                                            if ((b2 & 128) != 0) {
                                                wrap.position((i5 * d) + wrap.position());
                                            }
                                            byte[][] bArr4 = new byte[d];
                                            int[][] iArr = new int[d];
                                            int[] iArr2 = new int[d];
                                            int i7 = 0;
                                            while (true) {
                                                if (i7 < d) {
                                                    int i8 = wrap.get() & 255;
                                                    char c2 = c;
                                                    int i9 = wrap.get() & 255;
                                                    if (i8 <= i6) {
                                                        iArr2[i7] = i9;
                                                        byte[] bArr5 = new byte[(i9 + 1) / 2];
                                                        bArr4[i7] = bArr5;
                                                        wrap.get(bArr5);
                                                        iArr[i7] = new int[i8];
                                                        int i10 = 0;
                                                        while (i10 < i8) {
                                                            int i11 = i10;
                                                            iArr[i7][i11] = (int) m2i.d(i4, wrap);
                                                            int i12 = iArr[i7][i11];
                                                            if (i12 > i7 && i12 < d) {
                                                                i10 = i11 + 1;
                                                            }
                                                        }
                                                        i7++;
                                                        i6 = 4;
                                                        c = c2;
                                                    }
                                                } else {
                                                    int[] iArr3 = new int[d];
                                                    byte[][] bArr6 = new byte[d];
                                                    int i13 = d - 1;
                                                    while (i13 >= 0) {
                                                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                        messageDigest.update((byte) iArr[i13].length);
                                                        messageDigest.update((byte) iArr2[i13]);
                                                        messageDigest.update(bArr4[i13]);
                                                        int[] iArr4 = iArr[i13];
                                                        int length = iArr4.length;
                                                        int i14 = 0;
                                                        while (i14 < length) {
                                                            int i15 = iArr4[i14];
                                                            iArr3[i13] = Math.max(iArr3[i13], iArr3[i15] + 1);
                                                            messageDigest.update((byte) (iArr3[i15] >> 8));
                                                            messageDigest.update((byte) iArr3[i15]);
                                                            i14++;
                                                            b = b;
                                                        }
                                                        byte b3 = b;
                                                        for (int i16 : iArr[i13]) {
                                                            messageDigest.update(bArr6[i16]);
                                                        }
                                                        bArr6[i13] = messageDigest.digest();
                                                        i13--;
                                                        b = b3;
                                                    }
                                                    byte b4 = b;
                                                    int b5 = m2i.b(bArr4[d3], iArr[d3]);
                                                    if (b5 >= 0) {
                                                        byte[] bArr7 = new byte[35];
                                                        m2i.c(0, bArr7);
                                                        for (int i17 = 0; i17 < 267; i17++) {
                                                            int i18 = i17 + 4;
                                                            if (m2i.a(i18, bArr4[d3])) {
                                                                m2i.c(i18, bArr7);
                                                            }
                                                        }
                                                        m2i.c(276, bArr7);
                                                        m2i.c(277, bArr7);
                                                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                                        messageDigest2.update(b4);
                                                        messageDigest2.update((byte) 69);
                                                        messageDigest2.update(bArr7);
                                                        messageDigest2.update((byte) (iArr3[b5] >> 8));
                                                        messageDigest2.update((byte) iArr3[b5]);
                                                        messageDigest2.update(bArr6[b5]);
                                                        str2 = Utilities.f(messageDigest2.digest()).toLowerCase(Locale.ROOT);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (RuntimeException | NoSuchAlgorithmException unused2) {
                    }
                    str2 = null;
                    if (str2 != null) {
                        str4 = Base64.encodeToString(Utilities.w(str2), 2);
                    }
                    tLObject.msg_hash = str4;
                    fd5Var.d = false;
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        fd5Var.b.d(tLObject);
                    }
                    if (!fd5Var.e) {
                        fd5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                u41.c0(sc5.z(tL_error2, "widget sendTransfer"));
                if (tL_error2 != null && tL_error2.code == 400) {
                    ao0Var = new ao0((byte) 13);
                } else {
                    ao0Var = new ao0((byte) 14);
                }
                fd5Var.d = false;
                if (!fd5Var.f) {
                    fd5Var.f = true;
                    ao0Var.a(fd5Var.b);
                }
                if (!fd5Var.e) {
                    fd5Var.a.dismiss();
                    return;
                }
                return;
        }
    }

    public vn4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, d43 d43Var, Context context, vm6 vm6Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = d43Var;
        this.g = context;
        this.h = vm6Var;
        this.b = i;
    }
}
