package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class m88 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        n88 n88Var = (n88) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) cecVar.H;
        c15 c15Var = n88Var.h;
        y05 y05Var = n88Var.e;
        n88Var.a = savedStarGift.gift.id;
        n88Var.setPadding(0, 0, 0, 0);
        n88Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        n88Var.b = (TL_stars.starGiftAttributeBackdrop) c3b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        n88Var.c = (TL_stars.starGiftAttributePattern) c3b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        y05Var.d(n88Var.b);
        y05Var.e(n88Var.c);
        if (c15Var != null) {
            c15Var.setBackdrop(n88Var.b);
            String concat = "#".concat(pf6.E(savedStarGift.gift.num, ','));
            c15Var.b = concat;
            c15Var.a.h(9, concat, false);
        }
        n88Var.b(cecVar.e, false);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new n88(stbVar, context, true);
    }
}
