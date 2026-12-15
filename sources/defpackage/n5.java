package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        o5 o5Var = (o5) view;
        yz4 yz4Var = (yz4) zhcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) zhcVar.H;
        View.OnClickListener onClickListener = zhcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new bn(yz4Var.c, vxb.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) fi6.a0(null, null, 2131750260, yz4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) g9b.c1(false, "⭐️".concat(fi6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = fi6.a0(null, null, 2131750259, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        ctb ctbVar = new ctb(o5Var.getContext(), o5Var.a);
        ctbVar.b(spannableStringBuilder).setFilled(true);
        ctbVar.o(fi6.M0(2131750262, null), o5Var.b, ri3.n(tL_StarGiftAuctionAcquiredGift.peer), new ch2(o5Var, onClickListener, (byte) 17));
        ctbVar.h(tL_StarGiftAuctionAcquiredGift.date, fi6.M0(2131750266, null));
        ctbVar.f(fi6.M0(2131750267, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(ctbVar, x2f.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
