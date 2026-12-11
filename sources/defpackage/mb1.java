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
public final class mb1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public mb1(xy2 xy2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = xy2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        xg4 xg4Var;
        xg4 xg4Var2;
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
                zy2 zy2Var = ((xy2) this.d).b;
                zy2Var.f0 = false;
                zy2Var.g0 = str2;
                if (str2 == null) {
                    zy2Var.g0 = "";
                }
                zy2Var.h0 = z;
                zy2Var.f(z2, true);
                return;
            case 2:
                df4 df4Var = (df4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                gf4 gf4Var = df4Var.d;
                if (z3) {
                    gf4Var.n.remove(str3);
                } else {
                    gf4Var.h.remove(str3);
                }
                es5 es5Var = df4Var.d.F;
                if (es5Var != null) {
                    Utilities.d.b(new wt1(es5Var, es5Var.a, str3, z3, (byte) 6));
                }
                gf4 gf4Var2 = df4Var.d;
                if (z4) {
                    int i = gf4Var2.s - 1;
                    gf4Var2.s = i;
                    if (i < 1 && (xg4Var2 = (xg4) gf4Var2.f.poll()) != null) {
                        df4Var.d.s++;
                        xg4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = gf4Var2.r - 1;
                gf4Var2.r = i2;
                if (i2 < 1 && (xg4Var = (xg4) gf4Var2.e.poll()) != null) {
                    df4Var.d.r++;
                    xg4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                xkc xkcVar = (xkc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                w85 w85Var = cVar.c;
                if (w85Var != null && TextUtils.equals(w85Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    xkcVar.a(null);
                    return;
                } else {
                    cVar.F(z5, z6, false, new p(cVar, xkcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                ms7 ms7Var = ((bt7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                am.g(str);
                if (str4.startsWith("@")) {
                    m41.b0(ms7Var).i(jh6.M0(2131743239, null)).j();
                    return;
                } else if (z8) {
                    m41.b0(ms7Var).i(jh6.M0(2131749092, null)).j();
                    return;
                } else {
                    m41.b0(ms7Var).k(false).j();
                    return;
                }
            case 5:
                tx9 tx9Var = (tx9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = tx9Var.w;
                if (!z11 && (nativeInstance = tx9Var.P) == nativeInstance2 && !z9 && !tx9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && tx9Var.Y == null) {
                            p11 p11Var = new p11(tx9Var.e, tx9Var.f, tx9Var.k(), tx9Var.P, new lx9(tx9Var, nativeInstance));
                            tx9Var.Y = p11Var;
                            p11Var.b.post(new cjc((byte) 6, p11Var, a.o()));
                            tx9Var.N();
                            p11 p11Var2 = tx9Var.Y;
                            Handler handler = p11Var2.b;
                            g11 g11Var = p11Var2.d;
                            Objects.requireNonNull(g11Var);
                            handler.post(new p01(g11Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    p11 p11Var3 = tx9Var.Y;
                    if (p11Var3 != null) {
                        p11Var3.k();
                        tx9Var.Y = null;
                    }
                    tx9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((sxa) ((bxc) this.d).c).i(z12, z13);
                return;
        }
    }

    public mb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public mb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
