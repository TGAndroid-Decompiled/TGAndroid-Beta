package defpackage;

import android.util.Size;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.TwoStepVerificationActivity;
public final class iy6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public iy6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy6.a():void");
    }

    private final void b() {
        jr9 jr9Var = (jr9) this.d;
        jr9Var.f.r3(true);
        xr9.k((e) this.c, this.b, new ur9(jr9Var, (byte) 2));
    }

    private final void c() {
        Size size;
        int i;
        boolean z;
        ww9 ww9Var = (ww9) this.c;
        boolean z2 = this.b;
        ew9 ew9Var = (ew9) this.d;
        if (!ww9Var.f) {
            return;
        }
        ww9Var.F = z2;
        if (z2) {
            size = ww9Var.c;
        } else {
            size = ww9Var.b;
        }
        ww9Var.a = size;
        if (z2) {
            i = ww9Var.l;
        } else {
            i = ww9Var.k;
        }
        ww9Var.j = i;
        if (z2) {
            z = ww9Var.o;
        } else {
            z = ww9Var.n;
        }
        ww9Var.m = z;
        gx9 gx9Var = ww9Var.N;
        if (gx9Var != null) {
            gx9Var.c = size;
            gx9Var.d = i;
            gx9Var.v();
            gx9Var.B = false;
            gx9Var.A = 0L;
        }
        ww9Var.Q = -1L;
        ww9Var.v0 = ew9Var;
        rw9 rw9Var = ww9Var.i;
        rw9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void d() {
        int i;
        String str;
        long cameraFlipElapsedMs;
        kw9 kw9Var = (kw9) this.d;
        gy9 gy9Var = (gy9) ((s89) this.c).b;
        int i2 = gy9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            zx9 zx9Var = kw9Var.a;
            by9 by9Var = kw9Var.c;
            ay9 ay9Var = kw9Var.b;
            gy9Var.t = zx9Var;
            gy9Var.u = ay9Var;
            gy9Var.v = by9Var;
            gy9Var.w = kw9Var.e;
            if (zx9Var == zx9.a) {
                if (gy9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (kw9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            gy9Var.c0 = i;
            gy9Var.n();
            rw9 rw9Var = gy9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(zx9Var);
            sb.append(", mode=");
            sb.append(ay9Var);
            sb.append(", recording=");
            sb.append(kw9Var.d);
            sb.append(", fps=");
            sb.append((int) by9Var.a);
            sb.append(", maxZoom=");
            sb.append(gy9Var.w);
            sb.append(", flash=");
            int i3 = gy9Var.c0;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        str = "null";
                    } else {
                        str = "SCREEN";
                    }
                } else {
                    str = "TORCH";
                }
            } else {
                str = "NONE";
            }
            sb.append(str);
            sb.append(", switch=");
            boolean z = this.b;
            sb.append(z);
            rw9Var.b(sb.toString());
            if (!z && !gy9Var.z) {
                return;
            }
            gy9Var.z = false;
            r rVar = (r) gy9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(zx9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            cg4.b(sb2.toString());
            rVar.q();
            gy9Var.o();
        }
    }

    private final void e() {
        hk5 hk5Var = (hk5) this.c;
        uy9 uy9Var = (uy9) this.d;
        if (this.b) {
            mj7.s1(hk5Var.a).n0(true);
            uy9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(3)));
        }
        hk5Var.dismiss();
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        tua tuaVar = (tua) this.c;
        boolean z = this.b;
        bf7 bf7Var = (bf7) this.d;
        vua vuaVar = tuaVar.a;
        if (z) {
            inputsimbinddiagnosticevent = tuaVar.a("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            vuaVar.a();
            bf7Var.run();
            return;
        }
        vuaVar.g = true;
        vuaVar.c(inputsimbinddiagnosticevent);
        fq9 fq9Var = new fq9(vuaVar, new boolean[1], bf7Var, (byte) 29);
        if (ConnectionsManager.getInstance(vuaVar.a).getCurrentTime() >= vuaVar.f && vuaVar.i(fq9Var)) {
            Utilities.d.c(fq9Var, 5000L);
        } else {
            fq9Var.run();
        }
    }

    private final void g() {
        ((smc) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void h() {
        ((zz4) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void i() {
        ((xg2) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void j() {
        ((TwoStepVerificationActivity) this.c).o0((byte[]) this.d, this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy6.run():void");
    }

    public iy6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
