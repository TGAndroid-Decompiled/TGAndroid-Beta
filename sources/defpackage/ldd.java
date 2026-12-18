package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class ldd extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        mdd mddVar = (mdd) view;
        zdd zddVar = mddVar.C0;
        if (zddVar != null) {
            zddVar.h.remove(mddVar);
        }
        ValueAnimator valueAnimator = mddVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        mddVar.D0 = 1.0f;
        mddVar.H.setAlpha(1.0f);
        mddVar.B0 = (TL_wallet.nftItem) zqcVar.H;
        mddVar.C0 = (zdd) zqcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = mddVar.B0.gift;
        mddVar.k(false, true, 0.0f);
        mddVar.i(savedStarGift, true, false);
        zdd zddVar2 = mddVar.C0;
        if (zddVar2 != null) {
            zddVar2.i(mddVar);
        }
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        ?? o75Var = new o75(i, f6cVar, context);
        o75Var.D0 = 1.0f;
        o75Var.setStateListAnimator(null);
        o75Var.setWillNotDraw(false);
        return o75Var;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) zqcVar.H).address, ((TL_wallet.nftItem) zqcVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
