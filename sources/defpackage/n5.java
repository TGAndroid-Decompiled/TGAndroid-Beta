package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        o5 o5Var = (o5) view;
        yx4 yx4Var = (yx4) hdcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) hdcVar.H;
        View.OnClickListener onClickListener = hdcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new gm(yx4Var.c, etb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) ue6.a0(null, null, 2131750262, yx4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new edc(gl.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) m4b.b1(false, "⭐️".concat(ue6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = ue6.a0(null, null, 2131750261, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        lob lobVar = new lob(o5Var.getContext(), o5Var.a);
        lobVar.b(spannableStringBuilder).setFilled(true);
        lobVar.o(ue6.M0(2131750264, null), o5Var.b, bh3.n(tL_StarGiftAuctionAcquiredGift.peer), new yf2(o5Var, onClickListener, (byte) 17));
        lobVar.h(tL_StarGiftAuctionAcquiredGift.date, ue6.M0(2131750268, null));
        lobVar.f(ue6.M0(2131750269, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(lobVar, vxe.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
