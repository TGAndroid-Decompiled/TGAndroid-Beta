package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class l88 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        m88 m88Var = (m88) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) becVar.H;
        b15 b15Var = m88Var.h;
        x05 x05Var = m88Var.e;
        m88Var.a = savedStarGift.gift.id;
        m88Var.setPadding(0, 0, 0, 0);
        m88Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        m88Var.b = (TL_stars.starGiftAttributeBackdrop) b3b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        m88Var.c = (TL_stars.starGiftAttributePattern) b3b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        x05Var.d(m88Var.b);
        x05Var.e(m88Var.c);
        if (b15Var != null) {
            b15Var.setBackdrop(m88Var.b);
            String concat = "#".concat(of6.E(savedStarGift.gift.num, ','));
            b15Var.b = concat;
            b15Var.a.h(9, concat, false);
        }
        m88Var.b(becVar.e, false);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new m88(rtbVar, context, true);
    }
}
