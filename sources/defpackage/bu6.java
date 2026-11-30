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
public final class bu6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public bu6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu6.a():void");
    }

    private final void b() {
        em9 em9Var = (em9) this.b;
        np9 np9Var = (np9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        pp9 pp9Var = np9Var.w;
        Iterator it = np9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            qp9 m = pp9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (cq9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    xmb.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            cq9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        cq9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    xmb.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xmb.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (cq9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                xmb.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        cq9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    cq9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                xmb.d(pagetablecell, spannableStringBuilder2);
            }
        }
        pp9Var.invalidate();
        ml9 ml9Var = np9Var.F;
        if (ml9Var != null && np9Var.a != null) {
            ml9Var.a();
        }
        em9Var.L2();
    }

    private final void c() {
        int i;
        String str;
        cr9 cr9Var = (cr9) this.d;
        at9 at9Var = (at9) ((du8) this.b).b;
        int i2 = at9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            ts9 ts9Var = cr9Var.a;
            vs9 vs9Var = cr9Var.c;
            us9 us9Var = cr9Var.b;
            at9Var.t = ts9Var;
            at9Var.u = us9Var;
            at9Var.v = vs9Var;
            at9Var.w = cr9Var.e;
            if (ts9Var == ts9.a) {
                if (at9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (cr9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            at9Var.c0 = i;
            at9Var.n();
            kr9 kr9Var = at9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(ts9Var);
            sb.append(", mode=");
            sb.append(us9Var);
            sb.append(", recording=");
            sb.append(cr9Var.d);
            sb.append(", fps=");
            sb.append((int) vs9Var.a);
            sb.append(", maxZoom=");
            sb.append(at9Var.w);
            sb.append(", flash=");
            int i3 = at9Var.c0;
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
            kr9Var.b(sb.toString());
            if (!z && !at9Var.z) {
                return;
            }
            at9Var.z = false;
            r rVar = (r) at9Var.d.b;
            rVar.r0 = true;
            ed4.b("RoundVideo camera flip session ready: facing=" + ts9Var + ", elapsedMs=" + r.b(rVar));
            rVar.q();
            at9Var.o();
        }
    }

    private final void d() {
        zf5 zf5Var = (zf5) this.b;
        fp9 fp9Var = (fp9) this.d;
        if (this.c) {
            ef7.s1(zf5Var.a).n0(true);
            fp9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.o0(3)));
        }
        zf5Var.dismiss();
    }

    private final void e() {
        jw5 jw5Var = (jw5) this.d;
        ((Runnable) this.b).run();
        if (this.c) {
            jw5Var.v();
        }
    }

    private final void f() {
        ((ax4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((af2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((TwoStepVerificationActivity) this.b).m0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        rnc rncVar = (rnc) this.b;
        ao3 ao3Var = (ao3) this.d;
        mnc mncVar = rncVar.r;
        if (mncVar != null) {
            mncVar.detachCurrent();
            rncVar.r.d(this.c);
        }
        if (ao3Var != null) {
            ao3Var.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu6.run():void");
    }

    public bu6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
