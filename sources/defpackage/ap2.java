package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class ap2 extends dp2 {
    public final wf0 h;
    public final nd0 n;
    public final fp2 r;

    public ap2(fp2 fp2Var, Context context) {
        super(fp2Var, context);
        this.r = fp2Var;
        pgf pgfVar = new pgf(context, fp2Var.a, 0, false, new uo2(fp2Var, (byte) 4), new vo2(fp2Var, (byte) 3), new vo2(fp2Var, (byte) 4), fp2Var.K0);
        this.d = pgfVar;
        pgfVar.z1();
        pgf pgfVar2 = this.d;
        pgfVar2.j3.r = false;
        pgfVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, pm.M(60.0f) + pm.n);
        pm.F2(this.b);
        this.c.addView(fp2Var.y1, g2i.g());
        this.c.addView(this.d, g2i.g());
        this.c.addView(fp2Var.A1, g2i.g());
        a aVar = new a(context, fp2Var.K0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        bwe.l(this.a, 5, ave.A6, fp2Var.K0);
        bwe.l(this.a, 3, ave.t8, fp2Var.K0);
        this.a.setBackButtonImage(2131231249);
        bwe.l(this.a, 1, ave.s8, fp2Var.K0);
        this.a.setTitle(nth.l(fp2Var.o1));
        this.a.getTitleTextView().setTranslationX(-pm.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new tg2(this, (byte) 5));
        nd0 nd0Var = new nd0(fp2Var.o1);
        this.n = nd0Var;
        wf0 wf0Var = new wf0(getContext());
        this.h = wf0Var;
        wf0Var.setRoundRadius(pm.M(9.0f));
        wf0Var.g(fp2Var.o1, nd0Var);
        this.a.addView(wf0Var, g2i.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, g2i.e(-1, 56, 48));
        this.c.addView(fp2Var.w1, g2i.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        t6 y = this.a.y();
        y.setGlassMode(true);
        y.setTranslationX(-pm.M(7.0f));
        y.a(3, 2131232517);
        if (gd2.N(fp2Var.o1)) {
            y.a(2, 2131232130);
        }
        k61 k61Var = new k61(fp2Var.K0, getContext(), true);
        k61Var.f();
        if (gd2.w(27, fp2Var.o1)) {
            fn2 fn2Var = new fn2(2131231084, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) rf6.M0(2131751912, null));
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            k61Var.setText(spannableStringBuilder);
        } else {
            k61Var.setText(rf6.M0(2131747363, null));
        }
        fp2Var.q1 = k61Var;
        k61Var.setOnClickListener(new d81(this, (byte) 22));
        this.c.addView(k61Var, g2i.f(48.0f, -1, 80, pm.M(12.0f), 0, pm.M(12.0f), pm.M(12.0f) + pm.n));
        a();
    }

    @Override
    public final float b() {
        return qwh.a(this.r.k1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.w1.setTranslationY(Math.max(pm.M(8.0f) + pm.m, b() + pm.M(4.0f)));
    }
}
