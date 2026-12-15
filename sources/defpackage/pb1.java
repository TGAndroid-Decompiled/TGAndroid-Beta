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
public final class pb1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public pb1(kz2 kz2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = kz2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        lh4 lh4Var;
        lh4 lh4Var2;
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
                mz2 mz2Var = ((kz2) this.d).b;
                mz2Var.f0 = false;
                mz2Var.g0 = str2;
                if (str2 == null) {
                    mz2Var.g0 = "";
                }
                mz2Var.h0 = z;
                mz2Var.f(z2, true);
                return;
            case 2:
                rf4 rf4Var = (rf4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                uf4 uf4Var = rf4Var.d;
                if (z3) {
                    uf4Var.n.remove(str3);
                } else {
                    uf4Var.h.remove(str3);
                }
                zs5 zs5Var = rf4Var.d.F;
                if (zs5Var != null) {
                    Utilities.d.b(new wt1(zs5Var, zs5Var.a, str3, z3, (byte) 6));
                }
                uf4 uf4Var2 = rf4Var.d;
                if (z4) {
                    int i = uf4Var2.s - 1;
                    uf4Var2.s = i;
                    if (i < 1 && (lh4Var2 = (lh4) uf4Var2.f.poll()) != null) {
                        rf4Var.d.s++;
                        lh4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = uf4Var2.r - 1;
                uf4Var2.r = i2;
                if (i2 < 1 && (lh4Var = (lh4) uf4Var2.e.poll()) != null) {
                    rf4Var.d.r++;
                    lh4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                qmc qmcVar = (qmc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                n95 n95Var = cVar.c;
                if (n95Var != null && TextUtils.equals(n95Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    qmcVar.a(null);
                    return;
                } else {
                    cVar.F(z5, z6, false, new p(cVar, qmcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                jt7 jt7Var = ((yt7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                bm.g(str);
                if (str4.startsWith("@")) {
                    m41.b0(jt7Var).i(fi6.M0(2131743223, null)).j();
                    return;
                } else if (z8) {
                    m41.b0(jt7Var).i(fi6.M0(2131749083, null)).j();
                    return;
                } else {
                    m41.b0(jt7Var).k(false).j();
                    return;
                }
            case 5:
                yy9 yy9Var = (yy9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = yy9Var.w;
                if (!z11 && (nativeInstance = yy9Var.P) == nativeInstance2 && !z9 && !yy9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && yy9Var.Y == null) {
                            p11 p11Var = new p11(yy9Var.e, yy9Var.f, yy9Var.k(), yy9Var.P, new ry9(yy9Var, nativeInstance));
                            yy9Var.Y = p11Var;
                            p11Var.b.post(new vkc((byte) 6, p11Var, a.o()));
                            yy9Var.N();
                            p11 p11Var2 = yy9Var.Y;
                            Handler handler = p11Var2.b;
                            g11 g11Var = p11Var2.d;
                            Objects.requireNonNull(g11Var);
                            handler.post(new p01(g11Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    p11 p11Var3 = yy9Var.Y;
                    if (p11Var3 != null) {
                        p11Var3.k();
                        yy9Var.Y = null;
                    }
                    yy9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((jgc) ((uyc) this.d).c).q(z12, z13);
                return;
        }
    }

    public pb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public pb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
