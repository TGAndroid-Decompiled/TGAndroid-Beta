package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        o5 o5Var = (o5) view;
        kz4 kz4Var = (kz4) ggcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) ggcVar.H;
        View.OnClickListener onClickListener = ggcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new an(kz4Var.c, jwb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) jh6.a0(null, null, 2131750264, kz4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) t7b.c1(false, "⭐️".concat(jh6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = jh6.a0(null, null, 2131750263, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        qrb qrbVar = new qrb(o5Var.getContext(), o5Var.a);
        qrbVar.b(spannableStringBuilder).setFilled(true);
        qrbVar.o(jh6.M0(2131750266, null), o5Var.b, fi3.n(tL_StarGiftAuctionAcquiredGift.peer), new tg2(o5Var, onClickListener, (byte) 17));
        qrbVar.h(tL_StarGiftAuctionAcquiredGift.date, jh6.M0(2131750270, null));
        qrbVar.f(jh6.M0(2131750271, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(qrbVar, b1f.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
