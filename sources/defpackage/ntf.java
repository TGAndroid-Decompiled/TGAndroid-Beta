package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class ntf extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        otf otfVar = (otf) view;
        auf aufVar = otfVar.C0;
        if (aufVar != null) {
            aufVar.h.remove(otfVar);
        }
        ValueAnimator valueAnimator = otfVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        otfVar.D0 = 1.0f;
        otfVar.H.setAlpha(1.0f);
        otfVar.B0 = (TL_wallet.nftItem) v6fVar.H;
        otfVar.C0 = (auf) v6fVar.I;
        voc vocVar = new voc();
        vocVar.gift = otfVar.B0.gift;
        otfVar.k(false, true, 0.0f);
        otfVar.i(vocVar, true, false);
        auf aufVar2 = otfVar.C0;
        if (aufVar2 != null) {
            aufVar2.i(otfVar);
        }
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        ?? q45Var = new q45(i, uleVar, context);
        q45Var.D0 = 1.0f;
        q45Var.setStateListAnimator(null);
        q45Var.setWillNotDraw(false);
        return q45Var;
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) v6fVar.H).address, ((TL_wallet.nftItem) v6fVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
