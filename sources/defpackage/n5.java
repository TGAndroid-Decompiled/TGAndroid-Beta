package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        o5 o5Var = (o5) view;
        g55 g55Var = (g55) yrcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) yrcVar.H;
        View.OnClickListener onClickListener = yrcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new co(g55Var.c, d7c.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) uo6.a0(null, null, 2131750189, g55Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) eib.j1(false, "⭐️".concat(uo6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = uo6.a0(null, null, 2131750188, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        l2c l2cVar = new l2c(o5Var.getContext(), o5Var.a);
        l2cVar.b(spannableStringBuilder).setFilled(true);
        l2cVar.o(uo6.M0(2131750191, null), o5Var.b, im3.n(tL_StarGiftAuctionAcquiredGift.peer), new hj2(o5Var, onClickListener, (byte) 17));
        l2cVar.h(tL_StarGiftAuctionAcquiredGift.date, uo6.M0(2131750195, null));
        l2cVar.f(uo6.M0(2131750196, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(l2cVar, eff.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
