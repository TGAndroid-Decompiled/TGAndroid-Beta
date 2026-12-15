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
public final class hy6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public hy6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy6.a():void");
    }

    private final void b() {
        ir9 ir9Var = (ir9) this.d;
        ir9Var.f.r3(true);
        wr9.k((e) this.c, this.b, new tr9(ir9Var, (byte) 2));
    }

    private final void c() {
        Size size;
        int i;
        boolean z;
        vw9 vw9Var = (vw9) this.c;
        boolean z2 = this.b;
        dw9 dw9Var = (dw9) this.d;
        if (!vw9Var.f) {
            return;
        }
        vw9Var.F = z2;
        if (z2) {
            size = vw9Var.c;
        } else {
            size = vw9Var.b;
        }
        vw9Var.a = size;
        if (z2) {
            i = vw9Var.l;
        } else {
            i = vw9Var.k;
        }
        vw9Var.j = i;
        if (z2) {
            z = vw9Var.o;
        } else {
            z = vw9Var.n;
        }
        vw9Var.m = z;
        fx9 fx9Var = vw9Var.N;
        if (fx9Var != null) {
            fx9Var.c = size;
            fx9Var.d = i;
            fx9Var.v();
            fx9Var.B = false;
            fx9Var.A = 0L;
        }
        vw9Var.Q = -1L;
        vw9Var.v0 = dw9Var;
        qw9 qw9Var = vw9Var.i;
        qw9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void d() {
        int i;
        String str;
        long cameraFlipElapsedMs;
        jw9 jw9Var = (jw9) this.d;
        fy9 fy9Var = (fy9) ((r89) this.c).b;
        int i2 = fy9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            yx9 yx9Var = jw9Var.a;
            ay9 ay9Var = jw9Var.c;
            zx9 zx9Var = jw9Var.b;
            fy9Var.t = yx9Var;
            fy9Var.u = zx9Var;
            fy9Var.v = ay9Var;
            fy9Var.w = jw9Var.e;
            if (yx9Var == yx9.a) {
                if (fy9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (jw9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            fy9Var.c0 = i;
            fy9Var.n();
            qw9 qw9Var = fy9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(yx9Var);
            sb.append(", mode=");
            sb.append(zx9Var);
            sb.append(", recording=");
            sb.append(jw9Var.d);
            sb.append(", fps=");
            sb.append((int) ay9Var.a);
            sb.append(", maxZoom=");
            sb.append(fy9Var.w);
            sb.append(", flash=");
            int i3 = fy9Var.c0;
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
            qw9Var.b(sb.toString());
            if (!z && !fy9Var.z) {
                return;
            }
            fy9Var.z = false;
            r rVar = (r) fy9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(yx9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            bg4.b(sb2.toString());
            rVar.q();
            fy9Var.o();
        }
    }

    private final void e() {
        gk5 gk5Var = (gk5) this.c;
        ty9 ty9Var = (ty9) this.d;
        if (this.b) {
            lj7.s1(gk5Var.a).n0(true);
            ty9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(3)));
        }
        gk5Var.dismiss();
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        sua suaVar = (sua) this.c;
        boolean z = this.b;
        af7 af7Var = (af7) this.d;
        uua uuaVar = suaVar.a;
        if (z) {
            inputsimbinddiagnosticevent = suaVar.a("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            uuaVar.a();
            af7Var.run();
            return;
        }
        uuaVar.g = true;
        uuaVar.c(inputsimbinddiagnosticevent);
        eq9 eq9Var = new eq9(uuaVar, new boolean[1], af7Var, (byte) 29);
        if (ConnectionsManager.getInstance(uuaVar.a).getCurrentTime() >= uuaVar.f && uuaVar.i(eq9Var)) {
            Utilities.d.c(eq9Var, 5000L);
        } else {
            eq9Var.run();
        }
    }

    private final void g() {
        ((qmc) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void h() {
        ((yz4) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void i() {
        ((xg2) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void j() {
        ((TwoStepVerificationActivity) this.c).o0((byte[]) this.d, this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy6.run():void");
    }

    public hy6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
