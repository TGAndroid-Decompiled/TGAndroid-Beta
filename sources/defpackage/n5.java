package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        o5 o5Var = (o5) view;
        d05 d05Var = (d05) kicVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) kicVar.H;
        View.OnClickListener onClickListener = kicVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new bn(d05Var.c, gyb.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) ki6.a0(null, null, 2131750260, d05Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new hic(bm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) m9b.c1(false, "⭐️".concat(ki6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = ki6.a0(null, null, 2131750259, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        ptb ptbVar = new ptb(o5Var.getContext(), o5Var.a);
        ptbVar.b(spannableStringBuilder).setFilled(true);
        ptbVar.o(ki6.M0(2131750262, null), o5Var.b, si3.n(tL_StarGiftAuctionAcquiredGift.peer), new ch2(o5Var, onClickListener, (byte) 17));
        ptbVar.h(tL_StarGiftAuctionAcquiredGift.date, ki6.M0(2131750266, null));
        ptbVar.f(ki6.M0(2131750267, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(ptbVar, l3f.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
