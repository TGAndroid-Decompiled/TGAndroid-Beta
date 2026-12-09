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

    public mb1(az2 az2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = az2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        yg4 yg4Var;
        yg4 yg4Var2;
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
                cz2 cz2Var = ((az2) this.d).b;
                cz2Var.f0 = false;
                cz2Var.g0 = str2;
                if (str2 == null) {
                    cz2Var.g0 = "";
                }
                cz2Var.h0 = z;
                cz2Var.f(z2, true);
                return;
            case 2:
                ef4 ef4Var = (ef4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                hf4 hf4Var = ef4Var.d;
                if (z3) {
                    hf4Var.n.remove(str3);
                } else {
                    hf4Var.h.remove(str3);
                }
                fs5 fs5Var = ef4Var.d.F;
                if (fs5Var != null) {
                    Utilities.d.b(new zt1(fs5Var, fs5Var.a, str3, z3, (byte) 6));
                }
                hf4 hf4Var2 = ef4Var.d;
                if (z4) {
                    int i = hf4Var2.s - 1;
                    hf4Var2.s = i;
                    if (i < 1 && (yg4Var2 = (yg4) hf4Var2.f.poll()) != null) {
                        ef4Var.d.s++;
                        yg4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = hf4Var2.r - 1;
                hf4Var2.r = i2;
                if (i2 < 1 && (yg4Var = (yg4) hf4Var2.e.poll()) != null) {
                    ef4Var.d.r++;
                    yg4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                glc glcVar = (glc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                x85 x85Var = cVar.c;
                if (x85Var != null && TextUtils.equals(x85Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    glcVar.a(null);
                    return;
                } else {
                    cVar.F(z5, z6, false, new p(cVar, glcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                zs7 zs7Var = ((nt7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                bm.g(str);
                if (str4.startsWith("@")) {
                    m41.b0(zs7Var).i(kh6.M0(2131743253, null)).j();
                    return;
                } else if (z8) {
                    m41.b0(zs7Var).i(kh6.M0(2131749100, null)).j();
                    return;
                } else {
                    m41.b0(zs7Var).k(false).j();
                    return;
                }
            case 5:
                cy9 cy9Var = (cy9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = cy9Var.w;
                if (!z11 && (nativeInstance = cy9Var.P) == nativeInstance2 && !z9 && !cy9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && cy9Var.Y == null) {
                            p11 p11Var = new p11(cy9Var.e, cy9Var.f, cy9Var.k(), cy9Var.P, new ux9(cy9Var, nativeInstance));
                            cy9Var.Y = p11Var;
                            p11Var.b.post(new mjc((byte) 6, p11Var, a.o()));
                            cy9Var.N();
                            p11 p11Var2 = cy9Var.Y;
                            Handler handler = p11Var2.b;
                            g11 g11Var = p11Var2.d;
                            Objects.requireNonNull(g11Var);
                            handler.post(new p01(g11Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    p11 p11Var3 = cy9Var.Y;
                    if (p11Var3 != null) {
                        p11Var3.k();
                        cy9Var.Y = null;
                    }
                    cy9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((yxa) ((kxc) this.d).c).i(z12, z13);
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
