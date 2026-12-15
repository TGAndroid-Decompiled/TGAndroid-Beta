package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class a3d extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        b3d b3dVar = (b3d) view;
        n3d n3dVar = b3dVar.z0;
        if (n3dVar != null) {
            n3dVar.h.remove(b3dVar);
        }
        ValueAnimator valueAnimator = b3dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        b3dVar.A0 = 1.0f;
        b3dVar.E.setAlpha(1.0f);
        b3dVar.y0 = (TL_wallet.nftItem) gicVar.H;
        b3dVar.z0 = (n3d) gicVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = b3dVar.y0.gift;
        b3dVar.k(false, true, 0.0f);
        b3dVar.i(savedStarGift, true, false);
        n3d n3dVar2 = b3dVar.z0;
        if (n3dVar2 != null) {
            n3dVar2.i(b3dVar);
        }
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ?? j35Var = new j35(i, yxbVar, context);
        j35Var.A0 = 1.0f;
        j35Var.setStateListAnimator(null);
        j35Var.setWillNotDraw(false);
        return j35Var;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) gicVar.H).address, ((TL_wallet.nftItem) gicVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
