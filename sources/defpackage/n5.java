package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        o5 o5Var = (o5) view;
        h05 h05Var = (h05) ykcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) ykcVar.H;
        View.OnClickListener onClickListener = ykcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new bn(h05Var.c, p0c.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) wi6.a0(null, null, 2131750223, h05Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) fbb.c1(false, "⭐️".concat(wi6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = wi6.a0(null, null, 2131750222, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        vvb vvbVar = new vvb(o5Var.getContext(), o5Var.a);
        vvbVar.b(spannableStringBuilder).setFilled(true);
        vvbVar.o(wi6.M0(2131750225, null), o5Var.b, qi3.n(tL_StarGiftAuctionAcquiredGift.peer), new ch2(o5Var, onClickListener, (byte) 17));
        vvbVar.h(tL_StarGiftAuctionAcquiredGift.date, wi6.M0(2131750229, null));
        vvbVar.f(wi6.M0(2131750230, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(vvbVar, n6f.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
