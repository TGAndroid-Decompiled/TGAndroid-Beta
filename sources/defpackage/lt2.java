package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class lt2 extends ot2 {
    public final yg0 h;
    public final le0 n;
    public final qt2 r;

    public lt2(qt2 qt2Var, Context context) {
        super(qt2Var, context);
        this.r = qt2Var;
        yuc yucVar = new yuc(context, qt2Var.a, 0, false, new ft2(qt2Var, (byte) 4), new gt2(qt2Var, (byte) 3), new gt2(qt2Var, (byte) 4), qt2Var.K0);
        this.d = yucVar;
        yucVar.z1();
        yuc yucVar2 = this.d;
        yucVar2.j3.r = false;
        yucVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, cn.M(60.0f) + cn.n);
        cn.F2(this.b);
        this.c.addView(qt2Var.y1, mgf.g());
        this.c.addView(this.d, mgf.g());
        this.c.addView(qt2Var.A1, mgf.g());
        a aVar = new a(context, qt2Var.K0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        n9c.l(this.a, 5, l8c.A6, qt2Var.K0);
        n9c.l(this.a, 3, l8c.t8, qt2Var.K0);
        this.a.setBackButtonImage(2131231249);
        n9c.l(this.a, 1, l8c.s8, qt2Var.K0);
        this.a.setTitle(km3.l(qt2Var.o1));
        this.a.getTitleTextView().setTranslationX(-cn.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new bl2(this, (byte) 5));
        le0 le0Var = new le0(qt2Var.o1);
        this.n = le0Var;
        yg0 yg0Var = new yg0(getContext());
        this.h = yg0Var;
        yg0Var.setRoundRadius(cn.M(9.0f));
        yg0Var.g(qt2Var.o1, le0Var);
        this.a.addView(yg0Var, mgf.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, mgf.e(-1, 56, 48));
        this.c.addView(qt2Var.w1, mgf.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 y = this.a.y();
        y.setGlassMode(true);
        y.setTranslationX(-cn.M(7.0f));
        y.a(3, 2131232517);
        if (hh2.N(qt2Var.o1)) {
            y.a(2, 2131232130);
        }
        f81 f81Var = new f81(qt2Var.K0, getContext(), true);
        f81Var.f();
        if (hh2.w(27, qt2Var.o1)) {
            pr2 pr2Var = new pr2(2131231084, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) xo6.M0(2131751912, null));
            spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
            f81Var.setText(spannableStringBuilder);
        } else {
            f81Var.setText(xo6.M0(2131747393, null));
        }
        qt2Var.q1 = f81Var;
        f81Var.setOnClickListener(new z91(this, (byte) 22));
        this.c.addView(f81Var, mgf.f(48.0f, -1, 80, cn.M(12.0f), 0, cn.M(12.0f), cn.M(12.0f) + cn.n));
        a();
    }

    @Override
    public final float b() {
        return y9f.a(this.r.k1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.w1.setTranslationY(Math.max(cn.M(8.0f) + cn.m, b() + cn.M(4.0f)));
    }
}
