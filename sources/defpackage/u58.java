package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class u58 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        v58 v58Var = (v58) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) ebcVar.H;
        mz4 mz4Var = v58Var.h;
        iz4 iz4Var = v58Var.e;
        v58Var.a = savedStarGift.gift.id;
        v58Var.setPadding(0, 0, 0, 0);
        v58Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        v58Var.b = (TL_stars.starGiftAttributeBackdrop) e0b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        v58Var.c = (TL_stars.starGiftAttributePattern) e0b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        iz4Var.d(v58Var.b);
        iz4Var.e(v58Var.c);
        if (mz4Var != null) {
            mz4Var.setBackdrop(v58Var.b);
            String concat = "#".concat(nd6.E(savedStarGift.gift.num, ','));
            mz4Var.b = concat;
            mz4Var.a.h(9, concat, false);
        }
        v58Var.b(ebcVar.e, false);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new v58(wqbVar, context, true);
    }
}
