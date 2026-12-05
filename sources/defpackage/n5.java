package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        o5 o5Var = (o5) view;
        cz4 cz4Var = (cz4) rfcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) rfcVar.H;
        View.OnClickListener onClickListener = rfcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new pm(cz4Var.c, lvb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) ag6.a0(null, null, 2131750262, cz4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) t6b.b1(false, "⭐️".concat(ag6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = ag6.a0(null, null, 2131750261, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        rqb rqbVar = new rqb(o5Var.getContext(), o5Var.a);
        rqbVar.b(spannableStringBuilder).setFilled(true);
        rqbVar.o(ag6.M0(2131750264, null), o5Var.b, uh3.n(tL_StarGiftAuctionAcquiredGift.peer), new lg2(o5Var, onClickListener, (byte) 17));
        rqbVar.h(tL_StarGiftAuctionAcquiredGift.date, ag6.M0(2131750268, null));
        rqbVar.f(ag6.M0(2131750269, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(rqbVar, j0f.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
