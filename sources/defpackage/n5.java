package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        o5 o5Var = (o5) view;
        b05 b05Var = (b05) iicVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) iicVar.H;
        View.OnClickListener onClickListener = iicVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new bn(b05Var.c, eyb.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) ii6.a0(null, null, 2131750260, b05Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) k9b.c1(false, "⭐️".concat(ii6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = ii6.a0(null, null, 2131750259, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        mtb mtbVar = new mtb(o5Var.getContext(), o5Var.a);
        mtbVar.b(spannableStringBuilder).setFilled(true);
        mtbVar.o(ii6.M0(2131750262, null), o5Var.b, si3.n(tL_StarGiftAuctionAcquiredGift.peer), new ch2(o5Var, onClickListener, (byte) 17));
        mtbVar.h(tL_StarGiftAuctionAcquiredGift.date, ii6.M0(2131750266, null));
        mtbVar.f(ii6.M0(2131750267, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(mtbVar, j3f.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
