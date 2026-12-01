package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class uxc extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        vxc vxcVar = (vxc) view;
        hyc hycVar = vxcVar.y0;
        if (hycVar != null) {
            hycVar.h.remove(vxcVar);
        }
        ValueAnimator valueAnimator = vxcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        vxcVar.z0 = 1.0f;
        vxcVar.E.setAlpha(1.0f);
        vxcVar.x0 = (TL_wallet.nftItem) fdcVar.H;
        vxcVar.y0 = (hyc) fdcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = vxcVar.x0.gift;
        vxcVar.k(false, true, 0.0f);
        vxcVar.i(savedStarGift, true, false);
        hyc hycVar2 = vxcVar.y0;
        if (hycVar2 != null) {
            hycVar2.i(vxcVar);
        }
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        ?? h05Var = new h05(i, ysbVar, context);
        h05Var.z0 = 1.0f;
        h05Var.setStateListAnimator(null);
        h05Var.setWillNotDraw(false);
        return h05Var;
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) fdcVar.H).address, ((TL_wallet.nftItem) fdcVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
