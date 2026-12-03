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
public final class rv6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public rv6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv6.a():void");
    }

    private final void b() {
        xn9 xn9Var = (xn9) this.b;
        gr9 gr9Var = (gr9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        ir9 ir9Var = gr9Var.w;
        Iterator it = gr9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            jr9 m = ir9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (vr9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    wob.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            vr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        vr9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    wob.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wob.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (vr9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                wob.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        vr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    vr9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                wob.d(pagetablecell, spannableStringBuilder2);
            }
        }
        ir9Var.invalidate();
        fn9 fn9Var = gr9Var.F;
        if (fn9Var != null && gr9Var.a != null) {
            fn9Var.a();
        }
        xn9Var.P2();
    }

    private final void c() {
        int i;
        String str;
        vs9 vs9Var = (vs9) this.d;
        su9 su9Var = (su9) ((xc9) this.b).b;
        int i2 = su9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            lu9 lu9Var = vs9Var.a;
            nu9 nu9Var = vs9Var.c;
            mu9 mu9Var = vs9Var.b;
            su9Var.t = lu9Var;
            su9Var.u = mu9Var;
            su9Var.v = nu9Var;
            su9Var.w = vs9Var.e;
            if (lu9Var == lu9.a) {
                if (su9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (vs9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            su9Var.c0 = i;
            su9Var.n();
            dt9 dt9Var = su9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(lu9Var);
            sb.append(", mode=");
            sb.append(mu9Var);
            sb.append(", recording=");
            sb.append(vs9Var.d);
            sb.append(", fps=");
            sb.append((int) nu9Var.a);
            sb.append(", maxZoom=");
            sb.append(su9Var.w);
            sb.append(", flash=");
            int i3 = su9Var.c0;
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
            dt9Var.b(sb.toString());
            if (!z && !su9Var.z) {
                return;
            }
            su9Var.z = false;
            r rVar = (r) su9Var.d.b;
            rVar.r0 = true;
            ue4.b("RoundVideo camera flip session ready: facing=" + lu9Var + ", elapsedMs=" + r.b(rVar));
            rVar.q();
            su9Var.o();
        }
    }

    private final void d() {
        qh5 qh5Var = (qh5) this.b;
        zo9 zo9Var = (zo9) this.d;
        if (this.c) {
            yg7.s1(qh5Var.a).n0(true);
            zo9Var.run();
        } else {
            e S = LaunchActivity.S();
            if (S == null) {
                return;
            }
            S.presentFragment(new PremiumPreviewFragment(0, PremiumPreviewFragment.p0(3)));
        }
        qh5Var.dismiss();
    }

    private final void e() {
        by5 by5Var = (by5) this.d;
        ((Runnable) this.b).run();
        if (this.c) {
            by5Var.v();
        }
    }

    private final void f() {
        ((qy4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void g() {
        ((gg2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.d, this.c);
    }

    private final void i() {
        ((VideoCapturerDevice) this.b).lambda$init$4(this.c, (String) this.d);
    }

    private final void j() {
        spc spcVar = (spc) this.b;
        np3 np3Var = (np3) this.d;
        opc opcVar = spcVar.r;
        if (opcVar != null) {
            opcVar.detachCurrent();
            spcVar.r.d(this.c);
        }
        if (np3Var != null) {
            np3Var.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv6.run():void");
    }

    public rv6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
