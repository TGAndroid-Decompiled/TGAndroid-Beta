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
public final class tv6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public tv6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv6.a():void");
    }

    private final void b() {
        xn9 xn9Var = (xn9) this.b;
        hr9 hr9Var = (hr9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        jr9 jr9Var = hr9Var.w;
        Iterator it = hr9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            kr9 m = jr9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (wr9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    xob.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            wr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        wr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    xob.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xob.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (wr9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                xob.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        wr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    wr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                xob.d(pagetablecell, spannableStringBuilder2);
            }
        }
        jr9Var.invalidate();
        fn9 fn9Var = hr9Var.F;
        if (fn9Var != null && hr9Var.a != null) {
            fn9Var.a();
        }
        xn9Var.P2();
    }

    private final void c() {
        int i;
        String str;
        ws9 ws9Var = (ws9) this.d;
        tu9 tu9Var = (tu9) ((yc9) this.b).b;
        int i2 = tu9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            mu9 mu9Var = ws9Var.a;
            ou9 ou9Var = ws9Var.c;
            nu9 nu9Var = ws9Var.b;
            tu9Var.t = mu9Var;
            tu9Var.u = nu9Var;
            tu9Var.v = ou9Var;
            tu9Var.w = ws9Var.e;
            if (mu9Var == mu9.a) {
                if (tu9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (ws9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            tu9Var.c0 = i;
            tu9Var.n();
            et9 et9Var = tu9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(mu9Var);
            sb.append(", mode=");
            sb.append(nu9Var);
            sb.append(", recording=");
            sb.append(ws9Var.d);
            sb.append(", fps=");
            sb.append((int) ou9Var.a);
            sb.append(", maxZoom=");
            sb.append(tu9Var.w);
            sb.append(", flash=");
            int i3 = tu9Var.c0;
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
            et9Var.b(sb.toString());
            if (!z && !tu9Var.z) {
                return;
            }
            tu9Var.z = false;
            r rVar = (r) tu9Var.d.b;
            rVar.r0 = true;
            ve4.b("RoundVideo camera flip session ready: facing=" + mu9Var + ", elapsedMs=" + r.b(rVar));
            rVar.q();
            tu9Var.o();
        }
    }

    private final void d() {
        sh5 sh5Var = (sh5) this.b;
        zo9 zo9Var = (zo9) this.d;
        if (this.c) {
            ah7.s1(sh5Var.a).n0(true);
            zo9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
        }
        sh5Var.dismiss();
    }

    private final void e() {
        dy5 dy5Var = (dy5) this.d;
        ((Runnable) this.b).run();
        if (this.c) {
            dy5Var.v();
        }
    }

    private final void f() {
        ((sy4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((hg2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        tpc tpcVar = (tpc) this.b;
        op3 op3Var = (op3) this.d;
        ppc ppcVar = tpcVar.r;
        if (ppcVar != null) {
            ppcVar.detachCurrent();
            tpcVar.r.d(this.c);
        }
        if (op3Var != null) {
            op3Var.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv6.run():void");
    }

    public tv6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
