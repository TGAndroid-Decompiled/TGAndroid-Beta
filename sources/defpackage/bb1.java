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
public final class bb1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public bb1(qy2 qy2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = qy2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        fg4 fg4Var;
        fg4 fg4Var2;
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
                me4 me4Var = (me4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                pe4 pe4Var = me4Var.d;
                if (z3) {
                    pe4Var.n.remove(str3);
                } else {
                    pe4Var.h.remove(str3);
                }
                lq5 lq5Var = me4Var.d.F;
                if (lq5Var != null) {
                    Utilities.d.c(new qt1(lq5Var, lq5Var.a, str3, z3, (byte) 6));
                }
                pe4 pe4Var2 = me4Var.d;
                if (z4) {
                    int i = pe4Var2.s - 1;
                    pe4Var2.s = i;
                    if (i < 1 && (fg4Var2 = (fg4) pe4Var2.f.poll()) != null) {
                        me4Var.d.s++;
                        fg4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = pe4Var2.r - 1;
                pe4Var2.r = i2;
                if (i2 < 1 && (fg4Var = (fg4) pe4Var2.e.poll()) != null) {
                    me4Var.d.r++;
                    fg4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                pic picVar = (pic) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                c75 c75Var = cVar.c;
                if (c75Var != null && TextUtils.equals(c75Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    picVar.a(null);
                    return;
                } else {
                    cVar.F(z5, z6, false, new p(cVar, picVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                wq7 wq7Var = ((fr7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                ol.g(str);
                if (str4.startsWith("@")) {
                    b41.b0(wq7Var).i(of6.M0(2131743306, null)).j();
                    return;
                } else if (z8) {
                    b41.b0(wq7Var).i(of6.M0(2131749108, null)).j();
                    return;
                } else {
                    b41.b0(wq7Var).k(false).j();
                    return;
                }
            case 5:
                mv9 mv9Var = (mv9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = mv9Var.w;
                if (!z11 && (nativeInstance = mv9Var.P) == nativeInstance2 && !z9 && !mv9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && mv9Var.Y == null) {
                            e11 e11Var = new e11(mv9Var.e, mv9Var.f, mv9Var.k(), mv9Var.P, new fv9(mv9Var, nativeInstance));
                            mv9Var.Y = e11Var;
                            e11Var.b.post(new wgc((byte) 6, e11Var, a.o()));
                            mv9Var.N();
                            e11 e11Var2 = mv9Var.Y;
                            Handler handler = e11Var2.b;
                            v01 v01Var = e11Var2.d;
                            Objects.requireNonNull(v01Var);
                            handler.post(new e01(v01Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    e11 e11Var3 = mv9Var.Y;
                    if (e11Var3 != null) {
                        e11Var3.k();
                        mv9Var.Y = null;
                    }
                    mv9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((ipb) ((tuc) this.d).c).e(z12, z13);
                return;
        }
    }

    public bb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public bb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
