package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class rq2 extends uq2 {
    public final lf0 h;
    public final zc0 n;
    public final wq2 r;

    public rq2(wq2 wq2Var, Context context) {
        super(wq2Var, context);
        this.r = wq2Var;
        whc whcVar = new whc(context, wq2Var.a, 0, false, new kq2(wq2Var, (byte) 4), new lq2(wq2Var, (byte) 3), new lq2(wq2Var, (byte) 4), wq2Var.H0);
        this.d = whcVar;
        whcVar.y1();
        whc whcVar2 = this.d;
        whcVar2.h3.r = false;
        whcVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, am.M(60.0f) + am.n);
        am.E2(this.b);
        this.c.addView(wq2Var.v1, b1f.g());
        this.c.addView(this.d, b1f.g());
        this.c.addView(wq2Var.x1, b1f.g());
        a aVar = new a(context, wq2Var.H0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        hxb.l(this.a, 5, jwb.G6, wq2Var.H0);
        hxb.l(this.a, 3, jwb.z8, wq2Var.H0);
        this.a.setBackButtonImage(2131231246);
        hxb.l(this.a, 1, jwb.y8, wq2Var.H0);
        this.a.setTitle(fi3.l(wq2Var.l1));
        this.a.getTitleTextView().setTranslationX(-am.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new ii2(this, (byte) 5));
        zc0 zc0Var = new zc0(wq2Var.l1);
        this.n = zc0Var;
        lf0 lf0Var = new lf0(getContext());
        this.h = lf0Var;
        lf0Var.setRoundRadius(am.M(9.0f));
        lf0Var.g(wq2Var.l1, zc0Var);
        this.a.addView(lf0Var, b1f.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, b1f.e(-1, 56, 48));
        this.c.addView(wq2Var.t1, b1f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 x = this.a.x();
        x.setGlassMode(true);
        x.setTranslationX(-am.M(7.0f));
        x.a(3, 2131232512);
        if (ve2.N(wq2Var.l1)) {
            x.a(2, 2131232125);
        }
        l61 l61Var = new l61(wq2Var.H0, getContext(), true);
        l61Var.f();
        if (ve2.w(27, wq2Var.l1)) {
            wo2 wo2Var = new wo2(2131231083, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) jh6.M0(2131751948, null));
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            l61Var.setText(spannableStringBuilder);
        } else {
            l61Var.setText(jh6.M0(2131747489, null));
        }
        wq2Var.n1 = l61Var;
        l61Var.setOnClickListener(new u81(this, (byte) 21));
        this.c.addView(l61Var, b1f.f(48.0f, -1, 80, am.M(12.0f), 0, am.M(12.0f), am.M(12.0f) + am.n));
        a();
    }

    @Override
    public final float b() {
        return aue.a(this.r.h1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.t1.setTranslationY(Math.max(am.M(8.0f) + am.m, b() + am.M(4.0f)));
    }
}
