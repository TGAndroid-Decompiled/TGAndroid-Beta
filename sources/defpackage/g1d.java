package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class g1d extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        h1d h1dVar = (h1d) view;
        t1d t1dVar = h1dVar.z0;
        if (t1dVar != null) {
            t1dVar.h.remove(h1dVar);
        }
        ValueAnimator valueAnimator = h1dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        h1dVar.A0 = 1.0f;
        h1dVar.E.setAlpha(1.0f);
        h1dVar.y0 = (TL_wallet.nftItem) sgcVar.H;
        h1dVar.z0 = (t1d) sgcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = h1dVar.y0.gift;
        h1dVar.k(false, true, 0.0f);
        h1dVar.i(savedStarGift, true, false);
        t1d t1dVar2 = h1dVar.z0;
        if (t1dVar2 != null) {
            t1dVar2.i(h1dVar);
        }
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        ?? u25Var = new u25(i, iwbVar, context);
        u25Var.A0 = 1.0f;
        u25Var.setStateListAnimator(null);
        u25Var.setWillNotDraw(false);
        return u25Var;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) sgcVar.H).address, ((TL_wallet.nftItem) sgcVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
