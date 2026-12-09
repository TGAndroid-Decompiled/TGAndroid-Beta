package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class sq2 extends vq2 {
    public final lf0 h;
    public final zc0 n;
    public final xq2 r;

    public sq2(xq2 xq2Var, Context context) {
        super(xq2Var, context);
        this.r = xq2Var;
        gic gicVar = new gic(context, xq2Var.a, 0, false, new lq2(xq2Var, (byte) 4), new mq2(xq2Var, (byte) 3), new mq2(xq2Var, (byte) 4), xq2Var.H0);
        this.d = gicVar;
        gicVar.y1();
        gic gicVar2 = this.d;
        gicVar2.h3.r = false;
        gicVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
        bm.E2(this.b);
        this.c.addView(xq2Var.v1, k1f.g());
        this.c.addView(this.d, k1f.g());
        this.c.addView(xq2Var.x1, k1f.g());
        a aVar = new a(context, xq2Var.H0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        lxb.l(this.a, 5, nwb.G6, xq2Var.H0);
        lxb.l(this.a, 3, nwb.z8, xq2Var.H0);
        this.a.setBackButtonImage(2131231246);
        lxb.l(this.a, 1, nwb.y8, xq2Var.H0);
        this.a.setTitle(gi3.l(xq2Var.l1));
        this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new op2(this, (byte) 4));
        zc0 zc0Var = new zc0(xq2Var.l1);
        this.n = zc0Var;
        lf0 lf0Var = new lf0(getContext());
        this.h = lf0Var;
        lf0Var.setRoundRadius(bm.M(9.0f));
        lf0Var.g(xq2Var.l1, zc0Var);
        this.a.addView(lf0Var, k1f.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, k1f.e(-1, 56, 48));
        this.c.addView(xq2Var.t1, k1f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 x = this.a.x();
        x.setGlassMode(true);
        x.setTranslationX(-bm.M(7.0f));
        x.a(3, 2131232512);
        if (we2.N(xq2Var.l1)) {
            x.a(2, 2131232125);
        }
        l61 l61Var = new l61(xq2Var.H0, getContext(), true);
        l61Var.f();
        if (we2.w(27, xq2Var.l1)) {
            wo2 wo2Var = new wo2(2131231083, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) kh6.M0(2131751947, null));
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            l61Var.setText(spannableStringBuilder);
        } else {
            l61Var.setText(kh6.M0(2131747497, null));
        }
        xq2Var.n1 = l61Var;
        l61Var.setOnClickListener(new u81(this, (byte) 21));
        this.c.addView(l61Var, k1f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
        a();
    }

    @Override
    public final float b() {
        return iue.a(this.r.h1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.t1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, b() + bm.M(4.0f)));
    }
}
