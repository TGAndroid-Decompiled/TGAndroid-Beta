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

    public mb1(hz2 hz2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = hz2Var;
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
                jz2 jz2Var = ((hz2) this.d).b;
                jz2Var.f0 = false;
                jz2Var.g0 = str2;
                if (str2 == null) {
                    jz2Var.g0 = "";
                }
                jz2Var.h0 = z;
                jz2Var.f(z2, true);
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
                pt5 pt5Var = rf4Var.d.F;
                if (pt5Var != null) {
                    Utilities.d.b(new pt1(pt5Var, pt5Var.a, str3, z3, (byte) 6));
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
                cqc cqcVar = (cqc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                y95 y95Var = cVar.c;
                if (y95Var != null && TextUtils.equals(y95Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    cqcVar.a(null);
                    return;
                } else {
                    cVar.H(z5, z6, false, new p(cVar, cqcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                su7 su7Var = ((hv7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                bm.g(str);
                if (str4.startsWith("@")) {
                    j41.b0(su7Var).i(wi6.M0(2131743142, null)).j();
                    return;
                } else if (z8) {
                    j41.b0(su7Var).i(wi6.M0(2131749034, null)).j();
                    return;
                } else {
                    j41.b0(su7Var).k(false).j();
                    return;
                }
            case 5:
                x0a x0aVar = (x0a) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = x0aVar.w;
                if (!z11 && (nativeInstance = x0aVar.P) == nativeInstance2 && !z9 && !x0aVar.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && x0aVar.Y == null) {
                            m11 m11Var = new m11(x0aVar.e, x0aVar.f, x0aVar.k(), x0aVar.P, new r0a(x0aVar, nativeInstance));
                            x0aVar.Y = m11Var;
                            m11Var.b.post(new ync((byte) 6, m11Var, a.o()));
                            x0aVar.N();
                            m11 m11Var2 = x0aVar.Y;
                            Handler handler = m11Var2.b;
                            d11 d11Var = m11Var2.d;
                            Objects.requireNonNull(d11Var);
                            handler.post(new m01(d11Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    m11 m11Var3 = x0aVar.Y;
                    if (m11Var3 != null) {
                        m11Var3.k();
                        x0aVar.Y = null;
                    }
                    x0aVar.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((awb) ((o2d) this.d).c).d(z12, z13);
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
