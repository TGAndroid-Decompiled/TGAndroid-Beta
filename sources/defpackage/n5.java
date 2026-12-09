package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        o5 o5Var = (o5) view;
        mz4 mz4Var = (mz4) sgcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) sgcVar.H;
        View.OnClickListener onClickListener = sgcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new bn(mz4Var.c, nwb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) kh6.a0(null, null, 2131750263, mz4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) y7b.b1(false, "⭐️".concat(kh6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = kh6.a0(null, null, 2131750262, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        urb urbVar = new urb(o5Var.getContext(), o5Var.a);
        urbVar.b(spannableStringBuilder).setFilled(true);
        urbVar.o(kh6.M0(2131750265, null), o5Var.b, gi3.n(tL_StarGiftAuctionAcquiredGift.peer), new ug2(o5Var, onClickListener, (byte) 17));
        urbVar.h(tL_StarGiftAuctionAcquiredGift.date, kh6.M0(2131750269, null));
        urbVar.f(kh6.M0(2131750270, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(urbVar, k1f.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
