package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        o5 o5Var = (o5) view;
        ty4 ty4Var = (ty4) cecVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) cecVar.H;
        View.OnClickListener onClickListener = cecVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new om(ty4Var.c, xtb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) pf6.a0(null, null, 2131750262, ty4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) f5b.b1(false, "⭐️".concat(pf6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = pf6.a0(null, null, 2131750261, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        epb epbVar = new epb(o5Var.getContext(), o5Var.a);
        epbVar.b(spannableStringBuilder).setFilled(true);
        epbVar.o(pf6.M0(2131750264, null), o5Var.b, uh3.n(tL_StarGiftAuctionAcquiredGift.peer), new lg2(o5Var, onClickListener, (byte) 17));
        epbVar.h(tL_StarGiftAuctionAcquiredGift.date, pf6.M0(2131750268, null));
        epbVar.f(pf6.M0(2131750269, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(epbVar, tye.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
