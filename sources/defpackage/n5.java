package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        o5 o5Var = (o5) view;
        d55 d55Var = (d55) lceVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) lceVar.H;
        View.OnClickListener onClickListener = lceVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new ao(d55Var.c, ord.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) qo6.a0(null, null, 2131750189, d55Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) wib.j1(false, "⭐️".concat(qo6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = qo6.a0(null, null, 2131750188, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        wmd wmdVar = new wmd(o5Var.getContext(), o5Var.a);
        wmdVar.b(spannableStringBuilder).setFilled(true);
        wmdVar.o(qo6.M0(2131750191, null), o5Var.b, dm3.n(tL_StarGiftAuctionAcquiredGift.peer), new aj2(o5Var, onClickListener, (byte) 17));
        wmdVar.h(tL_StarGiftAuctionAcquiredGift.date, qo6.M0(2131750195, null));
        wmdVar.f(qo6.M0(2131750196, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(wmdVar, tzg.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
