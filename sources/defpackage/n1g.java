package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class n1g extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        o1g o1gVar = (o1g) view;
        y1g y1gVar = o1gVar.C0;
        if (y1gVar != null) {
            y1gVar.h.remove(o1gVar);
        }
        ValueAnimator valueAnimator = o1gVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        o1gVar.D0 = 1.0f;
        o1gVar.H.setAlpha(1.0f);
        o1gVar.B0 = (wud) affVar.H;
        o1gVar.C0 = (y1g) affVar.I;
        etc etcVar = new etc();
        etcVar.gift = o1gVar.B0.gift;
        o1gVar.k(false, true, 0.0f);
        o1gVar.i(etcVar, true, false);
        y1g y1gVar2 = o1gVar.C0;
        if (y1gVar2 != null) {
            y1gVar2.i(o1gVar);
        }
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        ?? x15Var = new x15(i, wueVar, context);
        x15Var.D0 = 1.0f;
        x15Var.setStateListAnimator(null);
        x15Var.setWillNotDraw(false);
        return x15Var;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        return TextUtils.equals(((wud) affVar.H).address, ((wud) affVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
