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
import org.telegram.ui.Wallet.c;
public final class jl4 implements rjf {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public jl4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, coe coeVar, na5 na5Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = coeVar;
        this.h = na5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        b7d b7dVar;
        un0 un0Var;
        String str2;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                wk0 wk0Var = (wk0) this.f;
                Context context = (Context) this.g;
                mj6 mj6Var = (mj6) this.h;
                int i = this.b;
                jgd jgdVar = (jgd) obj;
                jxb jxbVar = (jxb) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (jgdVar != null && jxbVar == null) {
                        try {
                            str = ww0.x(new JSONArray().put(ww0.y("protocol", "openid4vp-v1-unsigned", "data", ww0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", jgdVar.nonce, "dcql_query", ww0.x(new JSONArray().put(new JSONObject(jgdVar.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            return;
                        }
                        fy4 fy4Var = new fy4(str);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(fy4Var);
                        dy4 dy4Var = new dy4(zl2.k(arrayList), false);
                        CancellationSignal cancellationSignal = new CancellationSignal();
                        runnableArr[0] = new lj4(cancellationSignal, (byte) 3);
                        if (cancellationToken.isCancellationRequested()) {
                            cancellationSignal.cancel();
                            return;
                        } else {
                            wk0Var.d(context, dy4Var, cancellationSignal, new mc((byte) 0), new kl4(cancellationToken, taskCompletionSource, mj6Var, i, runnableArr));
                            return;
                        }
                    }
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(jxbVar));
                    return;
                }
                return;
            default:
                int i2 = this.b;
                c cVar = (c) this.c;
                String str3 = (String) this.d;
                byte[] bArr = (byte[]) this.e;
                byte[] bArr2 = (byte[]) this.f;
                coe coeVar = (coe) this.g;
                na5 na5Var = (na5) this.h;
                g8d g8dVar = (g8d) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (g8dVar != null) {
                    a2d a2dVar = g8dVar.update;
                    if (a2dVar instanceof b7d) {
                        b7dVar = (b7d) a2dVar;
                    } else {
                        b7dVar = null;
                    }
                    ArrayList<a2d> arrayList2 = g8dVar.updates;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        a2d a2dVar2 = arrayList2.get(i3);
                        i3++;
                        a2d a2dVar3 = a2dVar2;
                        if (a2dVar3 instanceof b7d) {
                            b7dVar = (b7d) a2dVar3;
                        }
                    }
                    Utilities.d.b(new og(i2, g8dVar, (byte) 2));
                } else {
                    b7dVar = null;
                }
                if (jxbVar2 != null && "WALLET_KEY_MISMATCH".equals(jxbVar2.text)) {
                    cVar.O();
                }
                byte b = 1;
                if (b7dVar != null && !TextUtils.isEmpty(b7dVar.msg_hash)) {
                    ?? tLObject = new TLObject();
                    ?? tLObject2 = new TLObject();
                    tLObject2.address = str3;
                    tLObject2.balance = cVar.C();
                    if (bArr2 != null) {
                        tLObject2.public_key = bArr;
                        tLObject2.state_init = bArr2;
                    }
                    tLObject.wallet = tLObject2;
                    String str4 = b7dVar.msg_hash;
                    byte[] bArr3 = coeVar.data_normal;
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
                                        int d = (int) uei.d(i4, wrap);
                                        long d2 = uei.d(i4, wrap);
                                        uei.d(i4, wrap);
                                        uei.d(i5, wrap);
                                        if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                            int d3 = (int) uei.d(i4, wrap);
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
                                                            iArr[i7][i11] = (int) uei.d(i4, wrap);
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
                                                    int b5 = uei.b(bArr4[d3], iArr[d3]);
                                                    if (b5 >= 0) {
                                                        byte[] bArr7 = new byte[35];
                                                        uei.c(0, bArr7);
                                                        for (int i17 = 0; i17 < 267; i17++) {
                                                            int i18 = i17 + 4;
                                                            if (uei.a(i18, bArr4[d3])) {
                                                                uei.c(i18, bArr7);
                                                            }
                                                        }
                                                        uei.c(276, bArr7);
                                                        uei.c(277, bArr7);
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
                    na5Var.d = false;
                    if (!na5Var.f) {
                        na5Var.f = true;
                        na5Var.b.d(tLObject);
                    }
                    if (!na5Var.e) {
                        na5Var.a.dismiss();
                        return;
                    }
                    return;
                }
                j41.d0(aa5.z(jxbVar2, "widget sendTransfer"));
                if (jxbVar2 != null && jxbVar2.code == 400) {
                    un0Var = new un0((byte) 13);
                } else {
                    un0Var = new un0((byte) 14);
                }
                na5Var.d = false;
                if (!na5Var.f) {
                    na5Var.f = true;
                    un0Var.a(na5Var.b);
                }
                if (!na5Var.e) {
                    na5Var.a.dismiss();
                    return;
                }
                return;
        }
    }

    public jl4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, wk0 wk0Var, Context context, mj6 mj6Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = wk0Var;
        this.g = context;
        this.h = mj6Var;
        this.b = i;
    }
}
