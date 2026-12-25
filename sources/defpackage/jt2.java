package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class jt2 extends mt2 {
    public final yg0 h;
    public final le0 n;
    public final ot2 r;

    public jt2(ot2 ot2Var, Context context) {
        super(ot2Var, context);
        this.r = ot2Var;
        ptc ptcVar = new ptc(context, ot2Var.a, 0, false, new dt2(ot2Var, (byte) 4), new et2(ot2Var, (byte) 3), new et2(ot2Var, (byte) 4), ot2Var.K0);
        this.d = ptcVar;
        ptcVar.z1();
        ptc ptcVar2 = this.d;
        ptcVar2.j3.r = false;
        ptcVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, cn.M(60.0f) + cn.n);
        cn.F2(this.b);
        this.c.addView(ot2Var.y1, eff.g());
        this.c.addView(this.d, eff.g());
        this.c.addView(ot2Var.A1, eff.g());
        a aVar = new a(context, ot2Var.K0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        f8c.l(this.a, 5, d7c.A6, ot2Var.K0);
        f8c.l(this.a, 3, d7c.t8, ot2Var.K0);
        this.a.setBackButtonImage(2131231249);
        f8c.l(this.a, 1, d7c.s8, ot2Var.K0);
        this.a.setTitle(im3.l(ot2Var.o1));
        this.a.getTitleTextView().setTranslationX(-cn.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new zk2(this, (byte) 5));
        le0 le0Var = new le0(ot2Var.o1);
        this.n = le0Var;
        yg0 yg0Var = new yg0(getContext());
        this.h = yg0Var;
        yg0Var.setRoundRadius(cn.M(9.0f));
        yg0Var.g(ot2Var.o1, le0Var);
        this.a.addView(yg0Var, eff.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, eff.e(-1, 56, 48));
        this.c.addView(ot2Var.w1, eff.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 z = this.a.z();
        z.setGlassMode(true);
        z.setTranslationX(-cn.M(7.0f));
        z.a(3, 2131232517);
        if (fh2.N(ot2Var.o1)) {
            z.a(2, 2131232130);
        }
        d81 d81Var = new d81(ot2Var.K0, getContext(), true);
        d81Var.f();
        if (fh2.w(27, ot2Var.o1)) {
            nr2 nr2Var = new nr2(2131231084, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) uo6.M0(2131751912, null));
            spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
            d81Var.setText(spannableStringBuilder);
        } else {
            d81Var.setText(uo6.M0(2131747396, null));
        }
        ot2Var.q1 = d81Var;
        d81Var.setOnClickListener(new x91(this, (byte) 22));
        this.c.addView(d81Var, eff.f(48.0f, -1, 80, cn.M(12.0f), 0, cn.M(12.0f), cn.M(12.0f) + cn.n));
        a();
    }

    @Override
    public final float b() {
        return e9f.a(this.r.k1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.w1.setTranslationY(Math.max(cn.M(8.0f) + cn.m, b() + cn.M(4.0f)));
    }
}
