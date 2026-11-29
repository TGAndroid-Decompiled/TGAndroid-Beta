package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        o5 o5Var = (o5) view;
        cx4 cx4Var = (cx4) ebcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) ebcVar.H;
        View.OnClickListener onClickListener = ebcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new hn(cx4Var.c, brb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) nd6.a0(null, null, 2131750238, cx4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) h2b.b1(false, "⭐️".concat(nd6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = nd6.a0(null, null, 2131750237, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        hmb hmbVar = new hmb(o5Var.getContext(), o5Var.a);
        hmbVar.b(spannableStringBuilder).setFilled(true);
        hmbVar.o(nd6.M0(2131750240, null), o5Var.b, fh3.n(tL_StarGiftAuctionAcquiredGift.peer), new bg2(o5Var, onClickListener, (byte) 17));
        hmbVar.h(tL_StarGiftAuctionAcquiredGift.date, nd6.M0(2131750244, null));
        hmbVar.f(nd6.M0(2131750245, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(hmbVar, dve.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
