package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class tpf extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        upf upfVar = (upf) view;
        hqf hqfVar = upfVar.C0;
        if (hqfVar != null) {
            hqfVar.h.remove(upfVar);
        }
        ValueAnimator valueAnimator = upfVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        upfVar.D0 = 1.0f;
        upfVar.H.setAlpha(1.0f);
        upfVar.B0 = (TL_wallet.nftItem) d3fVar.H;
        upfVar.C0 = (hqf) d3fVar.I;
        dmc dmcVar = new dmc();
        dmcVar.gift = upfVar.B0.gift;
        upfVar.k(false, true, 0.0f);
        upfVar.i(dmcVar, true, false);
        hqf hqfVar2 = upfVar.C0;
        if (hqfVar2 != null) {
            hqfVar2.i(upfVar);
        }
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        ?? p45Var = new p45(i, wieVar, context);
        p45Var.D0 = 1.0f;
        p45Var.setStateListAnimator(null);
        p45Var.setWillNotDraw(false);
        return p45Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) d3fVar.H).address, ((TL_wallet.nftItem) d3fVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
