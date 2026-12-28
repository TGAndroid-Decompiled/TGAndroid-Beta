package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class oq2 extends rq2 {
    public final cg0 h;
    public final sd0 n;
    public final tq2 r;

    public oq2(tq2 tq2Var, Context context) {
        super(tq2Var, context);
        this.r = tq2Var;
        t4f t4fVar = new t4f(context, tq2Var.a, 0, false, new iq2(tq2Var, (byte) 4), new jq2(tq2Var, (byte) 3), new jq2(tq2Var, (byte) 4), tq2Var.K0);
        this.d = t4fVar;
        t4fVar.z1();
        t4f t4fVar2 = this.d;
        t4fVar2.j3.r = false;
        t4fVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, nm.M(60.0f) + nm.n);
        nm.F2(this.b);
        this.c.addView(tq2Var.y1, nqh.g());
        this.c.addView(this.d, nqh.g());
        this.c.addView(tq2Var.A1, nqh.g());
        a aVar = new a(context, tq2Var.K0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        cke.l(this.a, 5, aje.A6, tq2Var.K0);
        cke.l(this.a, 3, aje.t8, tq2Var.K0);
        this.a.setBackButtonImage(2131231249);
        cke.l(this.a, 1, aje.s8, tq2Var.K0);
        this.a.setTitle(fj3.l(tq2Var.o1));
        this.a.getTitleTextView().setTranslationX(-nm.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new fi2(this, (byte) 5));
        sd0 sd0Var = new sd0(tq2Var.o1);
        this.n = sd0Var;
        cg0 cg0Var = new cg0(getContext());
        this.h = cg0Var;
        cg0Var.setRoundRadius(nm.M(9.0f));
        cg0Var.g(tq2Var.o1, sd0Var);
        this.a.addView(cg0Var, nqh.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, nqh.e(-1, 56, 48));
        this.c.addView(tq2Var.w1, nqh.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        r6 y = this.a.y();
        y.setGlassMode(true);
        y.setTranslationX(-nm.M(7.0f));
        y.a(3, 2131232517);
        if (pe2.N(tq2Var.o1)) {
            y.a(2, 2131232130);
        }
        v61 v61Var = new v61(tq2Var.K0, getContext(), true);
        v61Var.f();
        if (pe2.w(27, tq2Var.o1)) {
            so2 so2Var = new so2(2131231084, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) ki6.M0(2131751912, null));
            spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
            v61Var.setText(spannableStringBuilder);
        } else {
            v61Var.setText(ki6.M0(2131747396, null));
        }
        tq2Var.q1 = v61Var;
        v61Var.setOnClickListener(new o81(this, (byte) 22));
        this.c.addView(v61Var, nqh.f(48.0f, -1, 80, nm.M(12.0f), 0, nm.M(12.0f), nm.M(12.0f) + nm.n));
        a();
    }

    @Override
    public final float b() {
        return qkh.a(this.r.k1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.w1.setTranslationY(Math.max(nm.M(8.0f) + nm.m, b() + nm.M(4.0f)));
    }
}
