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
public final class db1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public db1(zx2 zx2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = zx2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        qe4 qe4Var;
        qe4 qe4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                return;
            case 1:
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                by2 by2Var = ((zx2) this.d).b;
                by2Var.f0 = false;
                by2Var.g0 = str;
                if (str == null) {
                    by2Var.g0 = "";
                }
                by2Var.h0 = z;
                by2Var.f(z2, true);
                return;
            case 2:
                xc4 xc4Var = (xc4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                ad4 ad4Var = xc4Var.d;
                if (z3) {
                    ad4Var.n.remove(str2);
                } else {
                    ad4Var.h.remove(str2);
                }
                mo5 mo5Var = xc4Var.d.F;
                if (mo5Var != null) {
                    Utilities.d.c(new pt1(mo5Var, mo5Var.a, str2, z3, (byte) 5));
                }
                ad4 ad4Var2 = xc4Var.d;
                if (z4) {
                    int i = ad4Var2.s - 1;
                    ad4Var2.s = i;
                    if (i < 1 && (qe4Var2 = (qe4) ad4Var2.f.poll()) != null) {
                        xc4Var.d.s++;
                        qe4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = ad4Var2.r - 1;
                ad4Var2.r = i2;
                if (i2 < 1 && (qe4Var = (qe4) ad4Var2.e.poll()) != null) {
                    xc4Var.d.r++;
                    qe4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                rfc rfcVar = (rfc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                d55 d55Var = cVar.c;
                if (d55Var != null && TextUtils.equals(d55Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    rfcVar.a(null);
                    return;
                } else {
                    cVar.E(z5, z6, false, new p(cVar, rfcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                vs9 vs9Var = (vs9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z7 = this.b;
                boolean z8 = this.c;
                boolean z9 = vs9Var.w;
                if (!z9 && (nativeInstance = vs9Var.P) == nativeInstance2 && !z7 && !vs9Var.h) {
                    if (z8) {
                        if (!z9 && nativeInstance != null && vs9Var.Y == null) {
                            g11 g11Var = new g11(vs9Var.e, vs9Var.f, vs9Var.k(), vs9Var.P, new os9(vs9Var, nativeInstance));
                            vs9Var.Y = g11Var;
                            g11Var.b.post(new zdc((byte) 6, g11Var, a.o()));
                            vs9Var.N();
                            g11 g11Var2 = vs9Var.Y;
                            Handler handler = g11Var2.b;
                            x01 x01Var = g11Var2.d;
                            Objects.requireNonNull(x01Var);
                            handler.post(new g01(x01Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    g11 g11Var3 = vs9Var.Y;
                    if (g11Var3 != null) {
                        g11Var3.k();
                        vs9Var.Y = null;
                    }
                    vs9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z10 = this.b;
                boolean z11 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((nmb) ((urc) this.d).c).j(z10, z11);
                return;
        }
    }

    public db1(xc4 xc4Var, boolean z, String str, boolean z2) {
        this.a = (byte) 2;
        this.d = xc4Var;
        this.b = z;
        this.e = str;
        this.c = z2;
    }

    public db1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }
}
