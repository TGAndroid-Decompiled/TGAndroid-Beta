package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class rxc extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        sxc sxcVar = (sxc) view;
        eyc eycVar = sxcVar.y0;
        if (eycVar != null) {
            eycVar.h.remove(sxcVar);
        }
        ValueAnimator valueAnimator = sxcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        sxcVar.z0 = 1.0f;
        sxcVar.E.setAlpha(1.0f);
        sxcVar.x0 = (TL_wallet.nftItem) cdcVar.H;
        sxcVar.y0 = (eyc) cdcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = sxcVar.x0.gift;
        sxcVar.k(false, true, 0.0f);
        sxcVar.i(savedStarGift, true, false);
        eyc eycVar2 = sxcVar.y0;
        if (eycVar2 != null) {
            eycVar2.i(sxcVar);
        }
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        ?? g05Var = new g05(i, vsbVar, context);
        g05Var.z0 = 1.0f;
        g05Var.setStateListAnimator(null);
        g05Var.setWillNotDraw(false);
        return g05Var;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) cdcVar.H).address, ((TL_wallet.nftItem) cdcVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
