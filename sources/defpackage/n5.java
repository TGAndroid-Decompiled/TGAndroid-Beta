package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        o5 o5Var = (o5) view;
        sy4 sy4Var = (sy4) becVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) becVar.H;
        View.OnClickListener onClickListener = becVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new om(sy4Var.c, wtb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) of6.a0(null, null, 2131750262, sy4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) e5b.b1(false, "⭐️".concat(of6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = of6.a0(null, null, 2131750261, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        dpb dpbVar = new dpb(o5Var.getContext(), o5Var.a);
        dpbVar.b(spannableStringBuilder).setFilled(true);
        dpbVar.o(of6.M0(2131750264, null), o5Var.b, uh3.n(tL_StarGiftAuctionAcquiredGift.peer), new lg2(o5Var, onClickListener, (byte) 17));
        dpbVar.h(tL_StarGiftAuctionAcquiredGift.date, of6.M0(2131750268, null));
        dpbVar.f(of6.M0(2131750269, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(dpbVar, sye.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
