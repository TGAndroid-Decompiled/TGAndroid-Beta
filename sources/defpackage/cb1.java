package defpackage;

import android.os.Handler;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class cb1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public cb1(ry2 ry2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = ry2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        hg4 hg4Var;
        hg4 hg4Var2;
        String str;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                return;
            case 1:
                String str2 = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                ty2 ty2Var = ((ry2) this.d).b;
                ty2Var.f0 = false;
                ty2Var.g0 = str2;
                if (str2 == null) {
                    ty2Var.g0 = "";
                }
                ty2Var.h0 = z;
                ty2Var.f(z2, true);
                return;
            case 2:
                ne4 ne4Var = (ne4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                qe4 qe4Var = ne4Var.d;
                if (z3) {
                    qe4Var.n.remove(str3);
                } else {
                    qe4Var.h.remove(str3);
                }
                nq5 nq5Var = ne4Var.d.F;
                if (nq5Var != null) {
                    Utilities.d.b(new rt1(nq5Var, nq5Var.a, str3, z3, (byte) 6));
                }
                qe4 qe4Var2 = ne4Var.d;
                if (z4) {
                    int i = qe4Var2.s - 1;
                    qe4Var2.s = i;
                    if (i < 1 && (hg4Var2 = (hg4) qe4Var2.f.poll()) != null) {
                        ne4Var.d.s++;
                        hg4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = qe4Var2.r - 1;
                qe4Var2.r = i2;
                if (i2 < 1 && (hg4Var = (hg4) qe4Var2.e.poll()) != null) {
                    ne4Var.d.r++;
                    hg4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                qic qicVar = (qic) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                e75 e75Var = cVar.c;
                if (e75Var != null && TextUtils.equals(e75Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    qicVar.a(null);
                    return;
                } else {
                    cVar.F(z5, z6, false, new p(cVar, qicVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                xq7 xq7Var = ((gr7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                pl.g(str);
                if (str4.startsWith("@")) {
                    c41.b0(xq7Var).i(qf6.M0(2131743303, null)).j();
                    return;
                } else if (z8) {
                    c41.b0(xq7Var).i(qf6.M0(2131749108, null)).j();
                    return;
                } else {
                    c41.b0(xq7Var).k(false).j();
                    return;
                }
            case 5:
                nv9 nv9Var = (nv9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = nv9Var.w;
                if (!z11 && (nativeInstance = nv9Var.P) == nativeInstance2 && !z9 && !nv9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && nv9Var.Y == null) {
                            f11 f11Var = new f11(nv9Var.e, nv9Var.f, nv9Var.k(), nv9Var.P, new gv9(nv9Var, nativeInstance));
                            nv9Var.Y = f11Var;
                            f11Var.b.post(new xgc((byte) 6, f11Var, a.o()));
                            nv9Var.N();
                            f11 f11Var2 = nv9Var.Y;
                            Handler handler = f11Var2.b;
                            w01 w01Var = f11Var2.d;
                            Objects.requireNonNull(w01Var);
                            handler.post(new f01(w01Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    f11 f11Var3 = nv9Var.Y;
                    if (f11Var3 != null) {
                        f11Var3.k();
                        nv9Var.Y = null;
                    }
                    nv9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((jpb) ((uuc) this.d).c).e(z12, z13);
                return;
        }
    }

    public cb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public cb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
