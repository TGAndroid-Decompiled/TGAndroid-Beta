package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class gvc extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        hvc hvcVar = (hvc) view;
        tvc tvcVar = hvcVar.y0;
        if (tvcVar != null) {
            tvcVar.h.remove(hvcVar);
        }
        ValueAnimator valueAnimator = hvcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hvcVar.z0 = 1.0f;
        hvcVar.E.setAlpha(1.0f);
        hvcVar.x0 = (TL_wallet.nftItem) tacVar.H;
        hvcVar.y0 = (tvc) tacVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = hvcVar.x0.gift;
        hvcVar.k(false, true, 0.0f);
        hvcVar.i(savedStarGift, true, false);
        tvc tvcVar2 = hvcVar.y0;
        if (tvcVar2 != null) {
            tvcVar2.i(hvcVar);
        }
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        ?? py4Var = new py4(i, kqbVar, context);
        py4Var.z0 = 1.0f;
        py4Var.setStateListAnimator(null);
        py4Var.setWillNotDraw(false);
        return py4Var;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) tacVar.H).address, ((TL_wallet.nftItem) tacVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
