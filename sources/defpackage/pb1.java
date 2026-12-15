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
        oh4 oh4Var;
        oh4 oh4Var2;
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
                uf4 uf4Var = (uf4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                xf4 xf4Var = uf4Var.d;
                if (z3) {
                    xf4Var.n.remove(str3);
                } else {
                    xf4Var.h.remove(str3);
                }
                ct5 ct5Var = uf4Var.d.F;
                if (ct5Var != null) {
                    Utilities.d.b(new wt1(ct5Var, ct5Var.a, str3, z3, (byte) 6));
                }
                xf4 xf4Var2 = uf4Var.d;
                if (z4) {
                    int i = xf4Var2.s - 1;
                    xf4Var2.s = i;
                    if (i < 1 && (oh4Var2 = (oh4) xf4Var2.f.poll()) != null) {
                        uf4Var.d.s++;
                        oh4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = xf4Var2.r - 1;
                xf4Var2.r = i2;
                if (i2 < 1 && (oh4Var = (oh4) xf4Var2.e.poll()) != null) {
                    uf4Var.d.r++;
                    oh4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                zmc zmcVar = (zmc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                q95 q95Var = cVar.c;
                if (q95Var != null && TextUtils.equals(q95Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    zmcVar.a(null);
                    return;
                } else {
                    cVar.F(z5, z6, false, new p(cVar, zmcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                nt7 nt7Var = ((cu7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                bm.g(str);
                if (str4.startsWith("@")) {
                    m41.b0(nt7Var).i(ii6.M0(2131743223, null)).j();
                    return;
                } else if (z8) {
                    m41.b0(nt7Var).i(ii6.M0(2131749083, null)).j();
                    return;
                } else {
                    m41.b0(nt7Var).k(false).j();
                    return;
                }
            case 5:
                cz9 cz9Var = (cz9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = cz9Var.w;
                if (!z11 && (nativeInstance = cz9Var.P) == nativeInstance2 && !z9 && !cz9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && cz9Var.Y == null) {
                            p11 p11Var = new p11(cz9Var.e, cz9Var.f, cz9Var.k(), cz9Var.P, new wy9(cz9Var, nativeInstance));
                            cz9Var.Y = p11Var;
                            p11Var.b.post(new elc((byte) 6, p11Var, a.o()));
                            cz9Var.N();
                            p11 p11Var2 = cz9Var.Y;
                            Handler handler = p11Var2.b;
                            g11 g11Var = p11Var2.d;
                            Objects.requireNonNull(g11Var);
                            handler.post(new p01(g11Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    p11 p11Var3 = cz9Var.Y;
                    if (p11Var3 != null) {
                        p11Var3.k();
                        cz9Var.Y = null;
                    }
                    cz9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((fza) ((fzc) this.d).c).j(z12, z13);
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
