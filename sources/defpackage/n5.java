package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        o5 o5Var = (o5) view;
        yx4 yx4Var = (yx4) cdcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) cdcVar.H;
        View.OnClickListener onClickListener = cdcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new gm(yx4Var.c, zsb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) ue6.a0(null, null, 2131750262, yx4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new zcc(gl.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) i4b.a1(false, "⭐️".concat(ue6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = ue6.a0(null, null, 2131750261, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        hob hobVar = new hob(o5Var.getContext(), o5Var.a);
        hobVar.b(spannableStringBuilder).setFilled(true);
        hobVar.o(ue6.M0(2131750264, null), o5Var.b, bh3.n(tL_StarGiftAuctionAcquiredGift.peer), new yf2(o5Var, onClickListener, (byte) 17));
        hobVar.h(tL_StarGiftAuctionAcquiredGift.date, ue6.M0(2131750268, null));
        hobVar.f(ue6.M0(2131750269, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(hobVar, rxe.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
