package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class bp2 extends fp2 {
    public final de0 h;
    public final rb0 n;
    public final hp2 r;

    public bp2(hp2 hp2Var, Context context) {
        super(hp2Var, context);
        this.r = hp2Var;
        odc odcVar = new odc(context, hp2Var.a, 0, false, new vo2(hp2Var, (byte) 4), new wo2(hp2Var, (byte) 3), new wo2(hp2Var, (byte) 4), hp2Var.J0);
        this.d = odcVar;
        odcVar.u1();
        odc odcVar2 = this.d;
        odcVar2.g3.r = false;
        odcVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, hl.M(60.0f) + hl.n);
        hl.C2(this.b);
        this.c.addView(hp2Var.z1, rwe.g());
        this.c.addView(this.d, rwe.g());
        this.c.addView(hp2Var.B1, rwe.g());
        a aVar = new a(context, hp2Var.J0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        vsb.l(this.a, 5, xrb.G6, hp2Var.J0);
        vsb.l(this.a, 3, xrb.z8, hp2Var.J0);
        this.a.setBackButtonImage(2131231246);
        vsb.l(this.a, 1, xrb.y8, hp2Var.J0);
        this.a.setTitle(ig3.l(hp2Var.p1));
        this.a.getTitleTextView().setTranslationX(-hl.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new ug2(this, (byte) 5));
        rb0 rb0Var = new rb0(hp2Var.p1);
        this.n = rb0Var;
        de0 de0Var = new de0(getContext());
        this.h = de0Var;
        de0Var.setRoundRadius(hl.M(9.0f));
        de0Var.g(hp2Var.p1, rb0Var);
        this.a.addView(de0Var, rwe.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, rwe.e(-1, 56, 48));
        this.c.addView(hp2Var.x1, rwe.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        r6 t = this.a.t();
        t.setGlassMode(true);
        t.setTranslationX(-hl.M(7.0f));
        t.a(3, 2131232505);
        if (gd2.N(hp2Var.p1)) {
            t.a(2, 2131232123);
        }
        d51 d51Var = new d51(hp2Var.J0, getContext(), true);
        d51Var.f();
        if (gd2.w(27, hp2Var.p1)) {
            gn2 gn2Var = new gn2(2131231083, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) xd6.M0(2131751946, null));
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
            d51Var.setText(spannableStringBuilder);
        } else {
            d51Var.setText(xd6.M0(2131747550, null));
        }
        hp2Var.r1 = d51Var;
        d51Var.setOnClickListener(new t81(this, (byte) 20));
        this.c.addView(d51Var, rwe.f(48.0f, -1, 80, hl.M(12.0f), 0, hl.M(12.0f), hl.M(12.0f) + hl.n));
        a();
    }

    @Override
    public final float b() {
        return ope.a(this.r.l1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.x1.setTranslationY(Math.max(hl.M(8.0f) + hl.m, b() + hl.M(4.0f)));
    }
}
