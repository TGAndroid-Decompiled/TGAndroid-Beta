package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class hze extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ize izeVar = (ize) view;
        uze uzeVar = izeVar.C0;
        if (uzeVar != null) {
            uzeVar.h.remove(izeVar);
        }
        ValueAnimator valueAnimator = izeVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        izeVar.D0 = 1.0f;
        izeVar.H.setAlpha(1.0f);
        izeVar.B0 = (TL_wallet.nftItem) lceVar.H;
        izeVar.C0 = (uze) lceVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = izeVar.B0.gift;
        izeVar.k(false, true, 0.0f);
        izeVar.i(savedStarGift, true, false);
        uze uzeVar2 = izeVar.C0;
        if (uzeVar2 != null) {
            uzeVar2.i(izeVar);
        }
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        ?? r85Var = new r85(i, krdVar, context);
        r85Var.D0 = 1.0f;
        r85Var.setStateListAnimator(null);
        r85Var.setWillNotDraw(false);
        return r85Var;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) lceVar.H).address, ((TL_wallet.nftItem) lceVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
