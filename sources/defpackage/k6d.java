package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class k6d extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        l6d l6dVar = (l6d) view;
        x6d x6dVar = l6dVar.z0;
        if (x6dVar != null) {
            x6dVar.h.remove(l6dVar);
        }
        ValueAnimator valueAnimator = l6dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        l6dVar.A0 = 1.0f;
        l6dVar.E.setAlpha(1.0f);
        l6dVar.y0 = (TL_wallet.nftItem) ykcVar.H;
        l6dVar.z0 = (x6d) ykcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = l6dVar.y0.gift;
        l6dVar.k(false, true, 0.0f);
        l6dVar.i(savedStarGift, true, false);
        x6d x6dVar2 = l6dVar.z0;
        if (x6dVar2 != null) {
            x6dVar2.i(l6dVar);
        }
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        ?? u35Var = new u35(i, k0cVar, context);
        u35Var.A0 = 1.0f;
        u35Var.setStateListAnimator(null);
        u35Var.setWillNotDraw(false);
        return u35Var;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) ykcVar.H).address, ((TL_wallet.nftItem) ykcVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
