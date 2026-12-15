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
public final class ey6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ey6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey6.a():void");
    }

    private final void b() {
        fr9 fr9Var = (fr9) this.d;
        fr9Var.f.r3(true);
        tr9.k((e) this.c, this.b, new qr9(fr9Var, (byte) 2));
    }

    private final void c() {
        Size size;
        int i;
        boolean z;
        sw9 sw9Var = (sw9) this.c;
        boolean z2 = this.b;
        aw9 aw9Var = (aw9) this.d;
        if (!sw9Var.f) {
            return;
        }
        sw9Var.F = z2;
        if (z2) {
            size = sw9Var.c;
        } else {
            size = sw9Var.b;
        }
        sw9Var.a = size;
        if (z2) {
            i = sw9Var.l;
        } else {
            i = sw9Var.k;
        }
        sw9Var.j = i;
        if (z2) {
            z = sw9Var.o;
        } else {
            z = sw9Var.n;
        }
        sw9Var.m = z;
        cx9 cx9Var = sw9Var.N;
        if (cx9Var != null) {
            cx9Var.c = size;
            cx9Var.d = i;
            cx9Var.v();
            cx9Var.B = false;
            cx9Var.A = 0L;
        }
        sw9Var.Q = -1L;
        sw9Var.v0 = aw9Var;
        nw9 nw9Var = sw9Var.i;
        nw9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void d() {
        int i;
        String str;
        long cameraFlipElapsedMs;
        gw9 gw9Var = (gw9) this.d;
        cy9 cy9Var = (cy9) ((o89) this.c).b;
        int i2 = cy9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            vx9 vx9Var = gw9Var.a;
            xx9 xx9Var = gw9Var.c;
            wx9 wx9Var = gw9Var.b;
            cy9Var.t = vx9Var;
            cy9Var.u = wx9Var;
            cy9Var.v = xx9Var;
            cy9Var.w = gw9Var.e;
            if (vx9Var == vx9.a) {
                if (cy9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (gw9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            cy9Var.c0 = i;
            cy9Var.n();
            nw9 nw9Var = cy9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(vx9Var);
            sb.append(", mode=");
            sb.append(wx9Var);
            sb.append(", recording=");
            sb.append(gw9Var.d);
            sb.append(", fps=");
            sb.append((int) xx9Var.a);
            sb.append(", maxZoom=");
            sb.append(cy9Var.w);
            sb.append(", flash=");
            int i3 = cy9Var.c0;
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
            nw9Var.b(sb.toString());
            if (!z && !cy9Var.z) {
                return;
            }
            cy9Var.z = false;
            r rVar = (r) cy9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(vx9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            zf4.b(sb2.toString());
            rVar.q();
            cy9Var.o();
        }
    }

    private final void e() {
        ek5 ek5Var = (ek5) this.c;
        ty9 ty9Var = (ty9) this.d;
        if (this.b) {
            ij7.s1(ek5Var.a).n0(true);
            ty9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(3)));
        }
        ek5Var.dismiss();
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        pua puaVar = (pua) this.c;
        boolean z = this.b;
        xe7 xe7Var = (xe7) this.d;
        rua ruaVar = puaVar.a;
        if (z) {
            inputsimbinddiagnosticevent = puaVar.a("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            ruaVar.a();
            xe7Var.run();
            return;
        }
        ruaVar.g = true;
        ruaVar.c(inputsimbinddiagnosticevent);
        aq9 aq9Var = new aq9(ruaVar, new boolean[1], xe7Var, (byte) 29);
        if (ConnectionsManager.getInstance(ruaVar.a).getCurrentTime() >= ruaVar.f && ruaVar.i(aq9Var)) {
            Utilities.d.c(aq9Var, 5000L);
        } else {
            aq9Var.run();
        }
    }

    private final void g() {
        ((jmc) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void h() {
        ((wz4) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void i() {
        ((xg2) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void j() {
        ((TwoStepVerificationActivity) this.c).o0((byte[]) this.d, this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey6.run():void");
    }

    public ey6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
