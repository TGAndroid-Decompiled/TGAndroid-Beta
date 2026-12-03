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
        uy4 uy4Var = (uy4) cecVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) cecVar.H;
        View.OnClickListener onClickListener = cecVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new pm(uy4Var.c, wtb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) qf6.a0(null, null, 2131750262, uy4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) f5b.b1(false, "⭐️".concat(qf6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = qf6.a0(null, null, 2131750261, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        epb epbVar = new epb(o5Var.getContext(), o5Var.a);
        epbVar.b(spannableStringBuilder).setFilled(true);
        epbVar.o(qf6.M0(2131750264, null), o5Var.b, vh3.n(tL_StarGiftAuctionAcquiredGift.peer), new mg2(o5Var, onClickListener, (byte) 17));
        epbVar.h(tL_StarGiftAuctionAcquiredGift.date, qf6.M0(2131750268, null));
        epbVar.f(qf6.M0(2131750269, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(epbVar, sye.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
