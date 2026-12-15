package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class r2d extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        s2d s2dVar = (s2d) view;
        e3d e3dVar = s2dVar.z0;
        if (e3dVar != null) {
            e3dVar.h.remove(s2dVar);
        }
        ValueAnimator valueAnimator = s2dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        s2dVar.A0 = 1.0f;
        s2dVar.E.setAlpha(1.0f);
        s2dVar.y0 = (TL_wallet.nftItem) zhcVar.H;
        s2dVar.z0 = (e3d) zhcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = s2dVar.y0.gift;
        s2dVar.k(false, true, 0.0f);
        s2dVar.i(savedStarGift, true, false);
        e3d e3dVar2 = s2dVar.z0;
        if (e3dVar2 != null) {
            e3dVar2.i(s2dVar);
        }
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        ?? h35Var = new h35(i, rxbVar, context);
        h35Var.A0 = 1.0f;
        h35Var.setStateListAnimator(null);
        h35Var.setWillNotDraw(false);
        return h35Var;
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) zhcVar.H).address, ((TL_wallet.nftItem) zhcVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
