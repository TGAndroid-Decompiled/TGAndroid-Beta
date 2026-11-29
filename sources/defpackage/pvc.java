package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class pvc extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        qvc qvcVar = (qvc) view;
        cwc cwcVar = qvcVar.y0;
        if (cwcVar != null) {
            cwcVar.h.remove(qvcVar);
        }
        ValueAnimator valueAnimator = qvcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        qvcVar.z0 = 1.0f;
        qvcVar.E.setAlpha(1.0f);
        qvcVar.x0 = (TL_wallet.nftItem) ebcVar.H;
        qvcVar.y0 = (cwc) ebcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = qvcVar.x0.gift;
        qvcVar.k(false, true, 0.0f);
        qvcVar.i(savedStarGift, true, false);
        cwc cwcVar2 = qvcVar.y0;
        if (cwcVar2 != null) {
            cwcVar2.i(qvcVar);
        }
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        ?? lz4Var = new lz4(i, wqbVar, context);
        lz4Var.z0 = 1.0f;
        lz4Var.setStateListAnimator(null);
        lz4Var.setWillNotDraw(false);
        return lz4Var;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) ebcVar.H).address, ((TL_wallet.nftItem) ebcVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
