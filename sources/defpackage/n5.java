package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        o5 o5Var = (o5) view;
        a05 a05Var = (a05) gicVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) gicVar.H;
        View.OnClickListener onClickListener = gicVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new bn(a05Var.c, cyb.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) hi6.a0(null, null, 2131750260, a05Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new dic(bm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) j9b.c1(false, "⭐️".concat(hi6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = hi6.a0(null, null, 2131750259, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        jtb jtbVar = new jtb(o5Var.getContext(), o5Var.a);
        jtbVar.b(spannableStringBuilder).setFilled(true);
        jtbVar.o(hi6.M0(2131750262, null), o5Var.b, si3.n(tL_StarGiftAuctionAcquiredGift.peer), new ch2(o5Var, onClickListener, (byte) 17));
        jtbVar.h(tL_StarGiftAuctionAcquiredGift.date, hi6.M0(2131750266, null));
        jtbVar.f(hi6.M0(2131750267, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(jtbVar, h3f.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
