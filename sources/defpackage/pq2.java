package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class pq2 extends sq2 {
    public final cg0 h;
    public final sd0 n;
    public final uq2 r;

    public pq2(uq2 uq2Var, Context context) {
        super(uq2Var, context);
        this.r = uq2Var;
        l8f l8fVar = new l8f(context, uq2Var.a, 0, false, new jq2(uq2Var, (byte) 4), new kq2(uq2Var, (byte) 3), new kq2(uq2Var, (byte) 4), uq2Var.K0);
        this.d = l8fVar;
        l8fVar.z1();
        l8f l8fVar2 = this.d;
        l8fVar2.j3.r = false;
        l8fVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, nm.M(60.0f) + nm.n);
        nm.F2(this.b);
        this.c.addView(uq2Var.y1, euh.g());
        this.c.addView(this.d, euh.g());
        this.c.addView(uq2Var.A1, euh.g());
        a aVar = new a(context, uq2Var.K0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        ane.l(this.a, 5, yle.A6, uq2Var.K0);
        ane.l(this.a, 3, yle.t8, uq2Var.K0);
        this.a.setBackButtonImage(2131231249);
        ane.l(this.a, 1, yle.s8, uq2Var.K0);
        this.a.setTitle(gj3.l(uq2Var.o1));
        this.a.getTitleTextView().setTranslationX(-nm.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new gi2(this, (byte) 5));
        sd0 sd0Var = new sd0(uq2Var.o1);
        this.n = sd0Var;
        cg0 cg0Var = new cg0(getContext());
        this.h = cg0Var;
        cg0Var.setRoundRadius(nm.M(9.0f));
        cg0Var.g(uq2Var.o1, sd0Var);
        this.a.addView(cg0Var, euh.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, euh.e(-1, 56, 48));
        this.c.addView(uq2Var.w1, euh.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        r6 y = this.a.y();
        y.setGlassMode(true);
        y.setTranslationX(-nm.M(7.0f));
        y.a(3, 2131232517);
        if (qe2.N(uq2Var.o1)) {
            y.a(2, 2131232130);
        }
        w61 w61Var = new w61(uq2Var.K0, getContext(), true);
        w61Var.f();
        if (qe2.w(27, uq2Var.o1)) {
            to2 to2Var = new to2(2131231084, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) fj6.M0(2131751912, null));
            spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
            w61Var.setText(spannableStringBuilder);
        } else {
            w61Var.setText(fj6.M0(2131747363, null));
        }
        uq2Var.q1 = w61Var;
        w61Var.setOnClickListener(new p81(this, (byte) 22));
        this.c.addView(w61Var, euh.f(48.0f, -1, 80, nm.M(12.0f), 0, nm.M(12.0f), nm.M(12.0f) + nm.n));
        a();
    }

    @Override
    public final float b() {
        return joh.a(this.r.k1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.w1.setTranslationY(Math.max(nm.M(8.0f) + nm.m, b() + nm.M(4.0f)));
    }
}
