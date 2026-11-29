package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Iterator;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.TwoStepVerificationActivity;
public final class tt6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public tt6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt6.a():void");
    }

    private final void b() {
        hl9 hl9Var = (hl9) this.b;
        po9 po9Var = (po9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        ro9 ro9Var = po9Var.w;
        Iterator it = po9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            so9 m = ro9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (ep9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    amb.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            ep9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        ep9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    amb.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(amb.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (ep9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                amb.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        ep9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    ep9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                amb.d(pagetablecell, spannableStringBuilder2);
            }
        }
        ro9Var.invalidate();
        pk9 pk9Var = po9Var.F;
        if (pk9Var != null && po9Var.a != null) {
            pk9Var.a();
        }
        hl9Var.K2();
    }

    private final void c() {
        int i;
        String str;
        eq9 eq9Var = (eq9) this.d;
        bs9 bs9Var = (bs9) ((et8) this.b).b;
        int i2 = bs9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            ur9 ur9Var = eq9Var.a;
            wr9 wr9Var = eq9Var.c;
            vr9 vr9Var = eq9Var.b;
            bs9Var.t = ur9Var;
            bs9Var.u = vr9Var;
            bs9Var.v = wr9Var;
            bs9Var.w = eq9Var.e;
            if (ur9Var == ur9.a) {
                if (bs9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (eq9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            bs9Var.c0 = i;
            bs9Var.n();
            mq9 mq9Var = bs9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(ur9Var);
            sb.append(", mode=");
            sb.append(vr9Var);
            sb.append(", recording=");
            sb.append(eq9Var.d);
            sb.append(", fps=");
            sb.append((int) wr9Var.a);
            sb.append(", maxZoom=");
            sb.append(bs9Var.w);
            sb.append(", flash=");
            int i3 = bs9Var.c0;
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
            boolean z = this.c;
            sb.append(z);
            mq9Var.b(sb.toString());
            if (!z && !bs9Var.z) {
                return;
            }
            bs9Var.z = false;
            r rVar = (r) bs9Var.d.b;
            rVar.r0 = true;
            fd4.b("RoundVideo camera flip session ready: facing=" + ur9Var + ", elapsedMs=" + r.b(rVar));
            rVar.q();
            bs9Var.o();
        }
    }

    private final void d() {
        qf5 qf5Var = (qf5) this.b;
        op9 op9Var = (op9) this.d;
        if (this.c) {
            ye7.t1(qf5Var.a).n0(true);
            op9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
        }
        qf5Var.dismiss();
    }

    private final void e() {
        bw5 bw5Var = (bw5) this.d;
        ((Runnable) this.b).run();
        if (this.c) {
            bw5Var.u();
        }
    }

    private final void f() {
        ((ax4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((wf2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        tmc tmcVar = (tmc) this.b;
        uo3 uo3Var = (uo3) this.d;
        pmc pmcVar = tmcVar.r;
        if (pmcVar != null) {
            pmcVar.detachCurrent();
            tmcVar.r.d(this.c);
        }
        if (uo3Var != null) {
            uo3Var.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt6.run():void");
    }

    public tt6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
