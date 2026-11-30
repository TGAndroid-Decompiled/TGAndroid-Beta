package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class qwc extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        rwc rwcVar = (rwc) view;
        dxc dxcVar = rwcVar.y0;
        if (dxcVar != null) {
            dxcVar.h.remove(rwcVar);
        }
        ValueAnimator valueAnimator = rwcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        rwcVar.z0 = 1.0f;
        rwcVar.E.setAlpha(1.0f);
        rwcVar.x0 = (TL_wallet.nftItem) accVar.H;
        rwcVar.y0 = (dxc) accVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = rwcVar.x0.gift;
        rwcVar.k(false, true, 0.0f);
        rwcVar.i(savedStarGift, true, false);
        dxc dxcVar2 = rwcVar.y0;
        if (dxcVar2 != null) {
            dxcVar2.i(rwcVar);
        }
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        ?? kz4Var = new kz4(i, trbVar, context);
        kz4Var.z0 = 1.0f;
        kz4Var.setStateListAnimator(null);
        kz4Var.setWillNotDraw(false);
        return kz4Var;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) accVar.H).address, ((TL_wallet.nftItem) accVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
