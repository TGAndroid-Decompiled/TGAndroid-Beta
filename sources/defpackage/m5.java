package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
public final class m5 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        n5 n5Var = (n5) view;
        c15 c15Var = (c15) d3fVar.I;
        zpc zpcVar = (zpc) d3fVar.H;
        View.OnClickListener onClickListener = d3fVar.E;
        int i = n5.c;
        n5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new nn(c15Var.c, aje.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) ki6.a0(null, null, 2131750189, c15Var.d.title, Integer.valueOf(zpcVar.gift_num), Integer.valueOf(zpcVar.round)));
        spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) s7b.j1(false, "⭐️".concat(ki6.E(zpcVar.bid_amount, ',')), 0.75f, null));
        String a0 = ki6.a0(null, null, 2131750188, Integer.valueOf(zpcVar.pos));
        nee neeVar = new nee(n5Var.getContext(), n5Var.a);
        neeVar.b(spannableStringBuilder).setFilled(true);
        neeVar.o(ki6.M0(2131750191, null), n5Var.b, fj3.n(zpcVar.peer), new og2(n5Var, onClickListener, (byte) 17));
        neeVar.h(zpcVar.date, ki6.M0(2131750195, null));
        neeVar.f(ki6.M0(2131750196, null), spannableStringBuilder2, a0, null, null);
        n5Var.addView(neeVar, nqh.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
