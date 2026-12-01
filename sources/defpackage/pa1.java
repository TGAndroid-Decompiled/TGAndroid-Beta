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
public final class pa1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public pa1(xx2 xx2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = xx2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        lf4 lf4Var;
        lf4 lf4Var2;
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
                zx2 zx2Var = ((xx2) this.d).b;
                zx2Var.f0 = false;
                zx2Var.g0 = str2;
                if (str2 == null) {
                    zx2Var.g0 = "";
                }
                zx2Var.h0 = z;
                zx2Var.f(z2, true);
                return;
            case 2:
                sd4 sd4Var = (sd4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                vd4 vd4Var = sd4Var.d;
                if (z3) {
                    vd4Var.n.remove(str3);
                } else {
                    vd4Var.h.remove(str3);
                }
                sp5 sp5Var = sd4Var.d.F;
                if (sp5Var != null) {
                    Utilities.d.c(new dt1(sp5Var, sp5Var.a, str3, z3, (byte) 6));
                }
                vd4 vd4Var2 = sd4Var.d;
                if (z4) {
                    int i = vd4Var2.s - 1;
                    vd4Var2.s = i;
                    if (i < 1 && (lf4Var2 = (lf4) vd4Var2.f.poll()) != null) {
                        sd4Var.d.s++;
                        lf4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = vd4Var2.r - 1;
                vd4Var2.r = i2;
                if (i2 < 1 && (lf4Var = (lf4) vd4Var2.e.poll()) != null) {
                    sd4Var.d.r++;
                    lf4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                shc shcVar = (shc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                j65 j65Var = cVar.c;
                if (j65Var != null && TextUtils.equals(j65Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    shcVar.a(null);
                    return;
                } else {
                    cVar.F(z5, z6, false, new p(cVar, shcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                gq7 gq7Var = ((pq7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                gl.g(str);
                if (str4.startsWith("@")) {
                    p31.b0(gq7Var).i(ve6.M0(2131743312, null)).j();
                    return;
                } else if (z8) {
                    p31.b0(gq7Var).i(ve6.M0(2131749108, null)).j();
                    return;
                } else {
                    p31.b0(gq7Var).k(false).j();
                    return;
                }
            case 5:
                wu9 wu9Var = (wu9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = wu9Var.w;
                if (!z11 && (nativeInstance = wu9Var.P) == nativeInstance2 && !z9 && !wu9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && wu9Var.Y == null) {
                            s01 s01Var = new s01(wu9Var.e, wu9Var.f, wu9Var.k(), wu9Var.P, new pu9(wu9Var, nativeInstance));
                            wu9Var.Y = s01Var;
                            s01Var.b.post(new agc((byte) 6, s01Var, a.o()));
                            wu9Var.N();
                            s01 s01Var2 = wu9Var.Y;
                            Handler handler = s01Var2.b;
                            j01 j01Var = s01Var2.d;
                            Objects.requireNonNull(j01Var);
                            handler.post(new sz0(j01Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    s01 s01Var3 = wu9Var.Y;
                    if (s01Var3 != null) {
                        s01Var3.k();
                        wu9Var.Y = null;
                    }
                    wu9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((pob) ((xtc) this.d).c).j(z12, z13);
                return;
        }
    }

    public pa1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public pa1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
