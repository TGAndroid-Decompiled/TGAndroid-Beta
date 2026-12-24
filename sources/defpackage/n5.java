package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        o5 o5Var = (o5) view;
        i55 i55Var = (i55) htcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) htcVar.H;
        View.OnClickListener onClickListener = htcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new co(i55Var.c, l8c.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) xo6.a0(null, null, 2131750190, i55Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) djb.j1(false, "⭐️".concat(xo6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = xo6.a0(null, null, 2131750189, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        r3c r3cVar = new r3c(o5Var.getContext(), o5Var.a);
        r3cVar.b(spannableStringBuilder).setFilled(true);
        r3cVar.o(xo6.M0(2131750192, null), o5Var.b, km3.n(tL_StarGiftAuctionAcquiredGift.peer), new jj2(o5Var, onClickListener, (byte) 17));
        r3cVar.h(tL_StarGiftAuctionAcquiredGift.date, xo6.M0(2131750196, null));
        r3cVar.f(xo6.M0(2131750197, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(r3cVar, mgf.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
