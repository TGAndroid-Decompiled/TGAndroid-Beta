package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        o5 o5Var = (o5) view;
        zx4 zx4Var = (zx4) fdcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) fdcVar.H;
        View.OnClickListener onClickListener = fdcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new gm(zx4Var.c, ctb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) ve6.a0(null, null, 2131750262, zx4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) l4b.a1(false, "⭐️".concat(ve6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = ve6.a0(null, null, 2131750261, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        kob kobVar = new kob(o5Var.getContext(), o5Var.a);
        kobVar.b(spannableStringBuilder).setFilled(true);
        kobVar.o(ve6.M0(2131750264, null), o5Var.b, bh3.n(tL_StarGiftAuctionAcquiredGift.peer), new yf2(o5Var, onClickListener, (byte) 17));
        kobVar.h(tL_StarGiftAuctionAcquiredGift.date, ve6.M0(2131750268, null));
        kobVar.f(ve6.M0(2131750269, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(kobVar, uxe.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
