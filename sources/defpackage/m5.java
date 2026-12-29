package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
public final class m5 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        n5 n5Var = (n5) view;
        d15 d15Var = (d15) v6fVar.I;
        rsc rscVar = (rsc) v6fVar.H;
        View.OnClickListener onClickListener = v6fVar.E;
        int i = n5.c;
        n5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new nn(d15Var.c, yle.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) fj6.a0(null, null, 2131750189, d15Var.d.title, Integer.valueOf(rscVar.gift_num), Integer.valueOf(rscVar.round)));
        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) l9b.j1(false, "⭐️".concat(fj6.E(rscVar.bid_amount, ',')), 0.75f, null));
        String a0 = fj6.a0(null, null, 2131750188, Integer.valueOf(rscVar.pos));
        jhe jheVar = new jhe(n5Var.getContext(), n5Var.a);
        jheVar.b(spannableStringBuilder).setFilled(true);
        jheVar.o(fj6.M0(2131750191, null), n5Var.b, gj3.n(rscVar.peer), new pg2(n5Var, onClickListener, (byte) 17));
        jheVar.h(rscVar.date, fj6.M0(2131750195, null));
        jheVar.f(fj6.M0(2131750196, null), spannableStringBuilder2, a0, null, null);
        n5Var.addView(jheVar, euh.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
