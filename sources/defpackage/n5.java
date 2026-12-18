package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class n5 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        o5 o5Var = (o5) view;
        e45 e45Var = (e45) zqcVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) zqcVar.H;
        View.OnClickListener onClickListener = zqcVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new cn(e45Var.c, j6c.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) on6.a0(null, null, 2131750236, e45Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) fhb.j1(false, "⭐️".concat(on6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = on6.a0(null, null, 2131750235, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        q1c q1cVar = new q1c(o5Var.getContext(), o5Var.a);
        q1cVar.b(spannableStringBuilder).setFilled(true);
        q1cVar.o(on6.M0(2131750238, null), o5Var.b, gl3.n(tL_StarGiftAuctionAcquiredGift.peer), new fi2(o5Var, onClickListener, (byte) 17));
        q1cVar.h(tL_StarGiftAuctionAcquiredGift.date, on6.M0(2131750242, null));
        q1cVar.f(on6.M0(2131750243, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(q1cVar, zdf.c(-2.0f, -1));
    }

    @Override
    public final boolean f() {
        return false;
    }
}
