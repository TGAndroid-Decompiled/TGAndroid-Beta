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
        kf4 kf4Var;
        kf4 kf4Var2;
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
                rd4 rd4Var = (rd4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                ud4 ud4Var = rd4Var.d;
                if (z3) {
                    ud4Var.n.remove(str3);
                } else {
                    ud4Var.h.remove(str3);
                }
                rp5 rp5Var = rd4Var.d.F;
                if (rp5Var != null) {
                    Utilities.d.c(new dt1(rp5Var, rp5Var.a, str3, z3, (byte) 6));
                }
                ud4 ud4Var2 = rd4Var.d;
                if (z4) {
                    int i = ud4Var2.s - 1;
                    ud4Var2.s = i;
                    if (i < 1 && (kf4Var2 = (kf4) ud4Var2.f.poll()) != null) {
                        rd4Var.d.s++;
                        kf4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = ud4Var2.r - 1;
                ud4Var2.r = i2;
                if (i2 < 1 && (kf4Var = (kf4) ud4Var2.e.poll()) != null) {
                    rd4Var.d.r++;
                    kf4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                vhc vhcVar = (vhc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                i65 i65Var = cVar.c;
                if (i65Var != null && TextUtils.equals(i65Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    vhcVar.a(null);
                    return;
                } else {
                    cVar.F(z5, z6, false, new p(cVar, vhcVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                hq7 hq7Var = ((qq7) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                gl.g(str);
                if (str4.startsWith("@")) {
                    p31.b0(hq7Var).i(ue6.M0(2131743307, null)).j();
                    return;
                } else if (z8) {
                    p31.b0(hq7Var).i(ue6.M0(2131749108, null)).j();
                    return;
                } else {
                    p31.b0(hq7Var).k(false).j();
                    return;
                }
            case 5:
                xu9 xu9Var = (xu9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = xu9Var.w;
                if (!z11 && (nativeInstance = xu9Var.P) == nativeInstance2 && !z9 && !xu9Var.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && xu9Var.Y == null) {
                            s01 s01Var = new s01(xu9Var.e, xu9Var.f, xu9Var.k(), xu9Var.P, new qu9(xu9Var, nativeInstance));
                            xu9Var.Y = s01Var;
                            s01Var.b.post(new cgc((byte) 6, s01Var, a.o()));
                            xu9Var.N();
                            s01 s01Var2 = xu9Var.Y;
                            Handler handler = s01Var2.b;
                            j01 j01Var = s01Var2.d;
                            Objects.requireNonNull(j01Var);
                            handler.post(new sz0(j01Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    s01 s01Var3 = xu9Var.Y;
                    if (s01Var3 != null) {
                        s01Var3.k();
                        xu9Var.Y = null;
                    }
                    xu9Var.Z = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((qob) ((ztc) this.d).c).j(z12, z13);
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
