package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.ui.ActionBar.a;
public final class jq2 extends mq2 {
    public final bf0 h;
    public final pc0 n;
    public final oq2 r;

    public jq2(oq2 oq2Var, Context context) {
        super(oq2Var, context);
        this.r = oq2Var;
        qfc qfcVar = new qfc(context, oq2Var.a, 0, false, new cq2(oq2Var, (byte) 4), new dq2(oq2Var, (byte) 3), new dq2(oq2Var, (byte) 4), oq2Var.H0);
        this.d = qfcVar;
        qfcVar.y1();
        qfc qfcVar2 = this.d;
        qfcVar2.g3.r = false;
        qfcVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, pl.M(60.0f) + pl.n);
        pl.D2(this.b);
        this.c.addView(oq2Var.v1, sye.g());
        this.c.addView(this.d, sye.g());
        this.c.addView(oq2Var.x1, sye.g());
        a aVar = new a(context, oq2Var.H0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        uub.l(this.a, 5, wtb.G6, oq2Var.H0);
        uub.l(this.a, 3, wtb.z8, oq2Var.H0);
        this.a.setBackButtonImage(2131231246);
        uub.l(this.a, 1, wtb.y8, oq2Var.H0);
        this.a.setTitle(vh3.l(oq2Var.l1));
        this.a.getTitleTextView().setTranslationX(-pl.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new fp2(this, (byte) 4));
        pc0 pc0Var = new pc0(oq2Var.l1);
        this.n = pc0Var;
        bf0 bf0Var = new bf0(getContext());
        this.h = bf0Var;
        bf0Var.setRoundRadius(pl.M(9.0f));
        bf0Var.g(oq2Var.l1, pc0Var);
        this.a.addView(bf0Var, sye.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, sye.e(-1, 56, 48));
        this.c.addView(oq2Var.t1, sye.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        r6 w = this.a.w();
        w.setGlassMode(true);
        w.setTranslationX(-pl.M(7.0f));
        w.a(3, 2131232506);
        if (oe2.N(oq2Var.l1)) {
            w.a(2, 2131232123);
        }
        b61 b61Var = new b61(oq2Var.H0, getContext(), true);
        b61Var.f();
        if (oe2.w(27, oq2Var.l1)) {
            no2 no2Var = new no2(2131231083, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) qf6.M0(2131751946, null));
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            b61Var.setText(spannableStringBuilder);
        } else {
            b61Var.setText(qf6.M0(2131747545, null));
        }
        oq2Var.n1 = b61Var;
        b61Var.setOnClickListener(new s91(this, (byte) 20));
        this.c.addView(b61Var, sye.f(48.0f, -1, 80, pl.M(12.0f), 0, pl.M(12.0f), pl.M(12.0f) + pl.n));
        a();
    }

    @Override
    public final float b() {
        return ure.a(this.r.h1.e) * super.b();
    }

    @Override
    public final void c() {
        super.c();
        this.r.t1.setTranslationY(Math.max(pl.M(8.0f) + pl.m, b() + pl.M(4.0f)));
    }
}
