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

    public cb1(qy2 qy2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = qy2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        qg4 qg4Var;
        qg4 qg4Var2;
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
                sy2 sy2Var = ((qy2) this.d).b;
                sy2Var.f0 = false;
                sy2Var.g0 = str2;
                if (str2 == null) {
                    sy2Var.g0 = "";
                }
                sy2Var.h0 = z;
                sy2Var.f(z2, true);
                return;
            case 2:
                we4 we4Var = (we4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                ze4 ze4Var = we4Var.d;
                if (z3) {
                    ze4Var.n.remove(str3);
                } else {
                    ze4Var.h.remove(str3);
                }
                uq5 uq5Var = we4Var.d.F;
                if (uq5Var != null) {
                    Utilities.d.b(new qt1(uq5Var, uq5Var.a, str3, z3, (byte) 6));
                }
                ze4 ze4Var2 = we4Var.d;
                if (z4) {
                    int i = ze4Var2.s - 1;
                    ze4Var2.s = i;
                    if (i < 1 && (qg4Var2 = (qg4) ze4Var2.f.poll()) != null) {
                        we4Var.d.s++;
                        qg4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = ze4Var2.r - 1;
                ze4Var2.r = i2;
                if (i2 < 1 && (qg4Var = (qg4) ze4Var2.e.poll()) != null) {
                    we4Var.d.r++;
                    qg4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                fkc fkcVar = (fkc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                m75 m75Var = cVar.c;
                if (m75Var != null && TextUtils.equals(m75Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    fkcVar.a(null);
                    return;
                } else {
                    cVar.F(z5, z6, false, new p(cVar, fkcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                lr7 lr7Var = ((bs7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                pl.g(str);
                if (str4.startsWith("@")) {
                    c41.b0(lr7Var).i(ag6.M0(2131743261, null)).j();
                    return;
                } else if (z8) {
                    c41.b0(lr7Var).i(ag6.M0(2131749108, null)).j();
                    return;
                } else {
                    c41.b0(lr7Var).k(false).j();
                    return;
                }
            case 5:
                uw9 uw9Var = (uw9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = uw9Var.w;
                if (!z11 && (nativeInstance = uw9Var.P) == nativeInstance2 && !z9 && !uw9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && uw9Var.Y == null) {
                            f11 f11Var = new f11(uw9Var.e, uw9Var.f, uw9Var.k(), uw9Var.P, new nw9(uw9Var, nativeInstance));
                            uw9Var.Y = f11Var;
                            f11Var.b.post(new mic((byte) 6, f11Var, a.o()));
                            uw9Var.N();
                            f11 f11Var2 = uw9Var.Y;
                            Handler handler = f11Var2.b;
                            w01 w01Var = f11Var2.d;
                            Objects.requireNonNull(w01Var);
                            handler.post(new f01(w01Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    f11 f11Var3 = uw9Var.Y;
                    if (f11Var3 != null) {
                        f11Var3.k();
                        uw9Var.Y = null;
                    }
                    uw9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((wqb) ((jwc) this.d).c).e(z12, z13);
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
