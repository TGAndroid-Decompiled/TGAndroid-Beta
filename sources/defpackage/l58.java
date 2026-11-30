package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class l58 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        m58 m58Var = (m58) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) tacVar.H;
        qy4 qy4Var = m58Var.h;
        my4 my4Var = m58Var.e;
        m58Var.a = savedStarGift.gift.id;
        m58Var.setPadding(0, 0, 0, 0);
        m58Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        m58Var.b = (TL_stars.starGiftAttributeBackdrop) wza.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        m58Var.c = (TL_stars.starGiftAttributePattern) wza.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        my4Var.d(m58Var.b);
        my4Var.e(m58Var.c);
        if (qy4Var != null) {
            qy4Var.setBackdrop(m58Var.b);
            String concat = "#".concat(sc6.E(savedStarGift.gift.num, ','));
            qy4Var.b = concat;
            qy4Var.a.h(9, concat, false);
        }
        m58Var.b(tacVar.e, false);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new m58(kqbVar, context, true);
    }
}
