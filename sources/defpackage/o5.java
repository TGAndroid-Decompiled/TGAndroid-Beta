package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
public final class o5 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        p5 p5Var = (p5) view;
        ny4 ny4Var = (ny4) affVar.I;
        bxc bxcVar = (bxc) affVar.H;
        View.OnClickListener onClickListener = affVar.E;
        int i = p5.c;
        p5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new pn(ny4Var.c, ave.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) rf6.a0(null, null, 2131750189, ny4Var.d.title, Integer.valueOf(bxcVar.gift_num), Integer.valueOf(bxcVar.round)));
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) n2b.j1(false, "⭐️".concat(rf6.E(bxcVar.bid_amount, ',')), 0.75f, null));
        String a0 = rf6.a0(null, null, 2131750188, Integer.valueOf(bxcVar.pos));
        mqe mqeVar = new mqe(p5Var.getContext(), p5Var.a);
        mqeVar.b(spannableStringBuilder).setFilled(true);
        mqeVar.o(rf6.M0(2131750191, null), p5Var.b, nth.n(bxcVar.peer), new cf2(p5Var, onClickListener, (byte) 17));
        mqeVar.h(bxcVar.date, rf6.M0(2131750195, null));
        mqeVar.f(rf6.M0(2131750196, null), spannableStringBuilder2, a0, null, null);
        p5Var.addView(mqeVar, g2i.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
