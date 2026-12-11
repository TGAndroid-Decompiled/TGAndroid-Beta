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
public final class jx6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public jx6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx6.a():void");
    }

    private final void b() {
        bq9 bq9Var = (bq9) this.d;
        bq9Var.f.r3(true);
        pq9.k((e) this.c, this.b, new mq9(bq9Var, (byte) 2));
    }

    private final void c() {
        Size size;
        int i;
        boolean z;
        lv9 lv9Var = (lv9) this.c;
        boolean z2 = this.b;
        tu9 tu9Var = (tu9) this.d;
        if (!lv9Var.f) {
            return;
        }
        lv9Var.F = z2;
        if (z2) {
            size = lv9Var.c;
        } else {
            size = lv9Var.b;
        }
        lv9Var.a = size;
        if (z2) {
            i = lv9Var.l;
        } else {
            i = lv9Var.k;
        }
        lv9Var.j = i;
        if (z2) {
            z = lv9Var.o;
        } else {
            z = lv9Var.n;
        }
        lv9Var.m = z;
        vv9 vv9Var = lv9Var.N;
        if (vv9Var != null) {
            vv9Var.c = size;
            vv9Var.d = i;
            vv9Var.v();
            vv9Var.B = false;
            vv9Var.A = 0L;
        }
        lv9Var.Q = -1L;
        lv9Var.v0 = tu9Var;
        gv9 gv9Var = lv9Var.i;
        gv9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void d() {
        int i;
        String str;
        long cameraFlipElapsedMs;
        zu9 zu9Var = (zu9) this.d;
        ww9 ww9Var = (ww9) ((uj9) this.c).b;
        int i2 = ww9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            pw9 pw9Var = zu9Var.a;
            rw9 rw9Var = zu9Var.c;
            qw9 qw9Var = zu9Var.b;
            ww9Var.t = pw9Var;
            ww9Var.u = qw9Var;
            ww9Var.v = rw9Var;
            ww9Var.w = zu9Var.e;
            if (pw9Var == pw9.a) {
                if (ww9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (zu9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            ww9Var.c0 = i;
            ww9Var.n();
            gv9 gv9Var = ww9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(pw9Var);
            sb.append(", mode=");
            sb.append(qw9Var);
            sb.append(", recording=");
            sb.append(zu9Var.d);
            sb.append(", fps=");
            sb.append((int) rw9Var.a);
            sb.append(", maxZoom=");
            sb.append(ww9Var.w);
            sb.append(", flash=");
            int i3 = ww9Var.c0;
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
            gv9Var.b(sb.toString());
            if (!z && !ww9Var.z) {
                return;
            }
            ww9Var.z = false;
            r rVar = (r) ww9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(pw9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            lf4.b(sb2.toString());
            rVar.q();
            ww9Var.o();
        }
    }

    private final void e() {
        jj5 jj5Var = (jj5) this.c;
        nx9 nx9Var = (nx9) this.d;
        if (this.b) {
            li7.s1(jj5Var.a).n0(true);
            nx9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.q0(3)));
        }
        jj5Var.dismiss();
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        hta htaVar = (hta) this.c;
        boolean z = this.b;
        zd7 zd7Var = (zd7) this.d;
        jta jtaVar = htaVar.a;
        if (z) {
            inputsimbinddiagnosticevent = htaVar.a("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            jtaVar.a();
            zd7Var.run();
            return;
        }
        jtaVar.g = true;
        jtaVar.c(inputsimbinddiagnosticevent);
        ep9 ep9Var = new ep9(jtaVar, new boolean[1], zd7Var, (byte) 27);
        if (ConnectionsManager.getInstance(jtaVar.a).getCurrentTime() >= jtaVar.f && jtaVar.i(ep9Var)) {
            Utilities.d.c(ep9Var, 5000L);
        } else {
            ep9Var.run();
        }
    }

    private final void g() {
        ((qkc) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void h() {
        ((iz4) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void i() {
        ((og2) this.c).a(Boolean.valueOf(this.b), (String) this.d);
    }

    private final void j() {
        ((TwoStepVerificationActivity) this.c).o0((byte[]) this.d, this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx6.run():void");
    }

    public jx6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
