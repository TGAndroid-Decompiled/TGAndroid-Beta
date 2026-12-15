package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class dr2 extends gr2 {
    public final mf0 h;
    public final ad0 n;
    public final ir2 r;

    public dr2(ir2 ir2Var, Context context) {
        super(ir2Var, context);
        this.r = ir2Var;
        wjc wjcVar = new wjc(context, ir2Var.a, 0, false, new wq2(ir2Var, (byte) 4), new xq2(ir2Var, (byte) 3), new xq2(ir2Var, (byte) 4), ir2Var.H0);
        this.d = wjcVar;
        wjcVar.y1();
        wjc wjcVar2 = this.d;
        wjcVar2.h3.r = false;
        wjcVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
        bm.E2(this.b);
        this.c.addView(ir2Var.v1, h3f.g());
        this.c.addView(this.d, h3f.g());
        this.c.addView(ir2Var.x1, h3f.g());
        a aVar = new a(context, ir2Var.H0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        ezb.l(this.a, 5, cyb.A6, ir2Var.H0);
        ezb.l(this.a, 3, cyb.t8, ir2Var.H0);
        this.a.setBackButtonImage(2131231246);
        ezb.l(this.a, 1, cyb.s8, ir2Var.H0);
        this.a.setTitle(si3.l(ir2Var.l1));
        this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new ui2(this, (byte) 5));
        ad0 ad0Var = new ad0(ir2Var.l1);
        this.n = ad0Var;
        mf0 mf0Var = new mf0(getContext());
        this.h = mf0Var;
        mf0Var.setRoundRadius(bm.M(9.0f));
        mf0Var.g(ir2Var.l1, ad0Var);
        this.a.addView(mf0Var, h3f.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, h3f.e(-1, 56, 48));
        this.c.addView(ir2Var.t1, h3f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 x = this.a.x();
        x.setGlassMode(true);
        x.setTranslationX(-bm.M(7.0f));
        x.a(3, 2131232512);
        if (bf2.N(ir2Var.l1)) {
            x.a(2, 2131232125);
        }
        o61 o61Var = new o61(ir2Var.H0, getContext(), true);
        o61Var.f();
        if (bf2.w(27, ir2Var.l1)) {
            ip2 ip2Var = new ip2(2131231083, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) hi6.M0(2131751948, null));
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
            o61Var.setText(spannableStringBuilder);
        } else {
            o61Var.setText(hi6.M0(2131747473, null));
        }
        ir2Var.n1 = o61Var;
        o61Var.setOnClickListener(new x81(this, (byte) 21));
        this.c.addView(o61Var, h3f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
        a();
    }

    @Override
    public final float b() {
        return gwe.a(this.r.h1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.t1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, b() + bm.M(4.0f)));
    }
}
