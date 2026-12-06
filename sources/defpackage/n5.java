package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        o5 o5Var = (o5) view;
        iz4 iz4Var = (iz4) yfcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) yfcVar.H;
        View.OnClickListener onClickListener = yfcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new um(iz4Var.c, svb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) fg6.a0(null, null, 2131750263, iz4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) c7b.b1(false, "⭐️".concat(fg6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = fg6.a0(null, null, 2131750262, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        zqb zqbVar = new zqb(o5Var.getContext(), o5Var.a);
        zqbVar.b(spannableStringBuilder).setFilled(true);
        zqbVar.o(fg6.M0(2131750265, null), o5Var.b, ai3.n(tL_StarGiftAuctionAcquiredGift.peer), new qg2(o5Var, onClickListener, (byte) 17));
        zqbVar.h(tL_StarGiftAuctionAcquiredGift.date, fg6.M0(2131750269, null));
        zqbVar.f(fg6.M0(2131750270, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(zqbVar, n0f.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
