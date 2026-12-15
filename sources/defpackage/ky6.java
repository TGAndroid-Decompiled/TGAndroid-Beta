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
public final class ky6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ky6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky6.a():void");
    }

    private final void b() {
        lr9 lr9Var = (lr9) this.d;
        lr9Var.f.r3(true);
        zr9.k((e) this.c, this.b, new wr9(lr9Var, (byte) 2));
    }

    private final void c() {
        Size size;
        int i;
        boolean z;
        yw9 yw9Var = (yw9) this.c;
        boolean z2 = this.b;
        gw9 gw9Var = (gw9) this.d;
        if (!yw9Var.f) {
            return;
        }
        yw9Var.F = z2;
        if (z2) {
            size = yw9Var.c;
        } else {
            size = yw9Var.b;
        }
        yw9Var.a = size;
        if (z2) {
            i = yw9Var.l;
        } else {
            i = yw9Var.k;
        }
        yw9Var.j = i;
        if (z2) {
            z = yw9Var.o;
        } else {
            z = yw9Var.n;
        }
        yw9Var.m = z;
        ix9 ix9Var = yw9Var.N;
        if (ix9Var != null) {
            ix9Var.c = size;
            ix9Var.d = i;
            ix9Var.v();
            ix9Var.B = false;
            ix9Var.A = 0L;
        }
        yw9Var.Q = -1L;
        yw9Var.v0 = gw9Var;
        tw9 tw9Var = yw9Var.i;
        tw9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void d() {
        int i;
        String str;
        long cameraFlipElapsedMs;
        mw9 mw9Var = (mw9) this.d;
        iy9 iy9Var = (iy9) ((u89) this.c).b;
        int i2 = iy9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            by9 by9Var = mw9Var.a;
            dy9 dy9Var = mw9Var.c;
            cy9 cy9Var = mw9Var.b;
            iy9Var.t = by9Var;
            iy9Var.u = cy9Var;
            iy9Var.v = dy9Var;
            iy9Var.w = mw9Var.e;
            if (by9Var == by9.a) {
                if (iy9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (mw9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            iy9Var.c0 = i;
            iy9Var.n();
            tw9 tw9Var = iy9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(by9Var);
            sb.append(", mode=");
            sb.append(cy9Var);
            sb.append(", recording=");
            sb.append(mw9Var.d);
            sb.append(", fps=");
            sb.append((int) dy9Var.a);
            sb.append(", maxZoom=");
            sb.append(iy9Var.w);
            sb.append(", flash=");
            int i3 = iy9Var.c0;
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
            tw9Var.b(sb.toString());
            if (!z && !iy9Var.z) {
                return;
            }
            iy9Var.z = false;
            r rVar = (r) iy9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(by9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            cg4.b(sb2.toString());
            rVar.q();
            iy9Var.o();
        }
    }

    private final void e() {
        jk5 jk5Var = (jk5) this.c;
        wy9 wy9Var = (wy9) this.d;
        if (this.b) {
            oj7.s1(jk5Var.a).n0(true);
            wy9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(3)));
        }
        jk5Var.dismiss();
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        vua vuaVar = (vua) this.c;
        boolean z = this.b;
        df7 df7Var = (df7) this.d;
        xua xuaVar = vuaVar.a;
        if (z) {
            inputsimbinddiagnosticevent = vuaVar.a("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            xuaVar.a();
            df7Var.run();
            return;
        }
        xuaVar.g = true;
        xuaVar.c(inputsimbinddiagnosticevent);
        hq9 hq9Var = new hq9(xuaVar, new boolean[1], df7Var, (byte) 29);
        if (ConnectionsManager.getInstance(xuaVar.a).getCurrentTime() >= xuaVar.f && xuaVar.i(hq9Var)) {
            Utilities.d.c(hq9Var, 5000L);
        } else {
            hq9Var.run();
        }
    }

    private final void g() {
        ((vmc) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void h() {
        ((b05) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void i() {
        ((xg2) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void j() {
        ((TwoStepVerificationActivity) this.c).o0((byte[]) this.d, this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky6.run():void");
    }

    public ky6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
