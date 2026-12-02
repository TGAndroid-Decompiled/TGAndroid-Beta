package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class ula extends q09 {
    public final uoa x;

    public ula(uoa uoaVar, Context context, mbb mbbVar, tla tlaVar) {
        super(context, mbbVar, tlaVar);
        this.x = uoaVar;
    }

    @Override
    public final void b() {
        yla ylaVar;
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        uoa uoaVar = this.x;
        ona[] onaVarArr = uoaVar.n0;
        if (onaVarArr != null) {
            for (ona onaVar : onaVarArr) {
                if (onaVar != null && (ylaVar = onaVar.h) != null) {
                    int paddingTop = ylaVar.getPaddingTop();
                    yla ylaVar2 = onaVar.h;
                    int paddingLeft = ylaVar2.getPaddingLeft();
                    int T = uoaVar.T(onaVar.F);
                    int paddingRight = onaVar.h.getPaddingRight();
                    yla ylaVar3 = onaVar.h;
                    int S = uoaVar.S(uoaVar.s0());
                    ylaVar3.i3 = S;
                    ylaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - onaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        ol.K(onaVar.h, new yka(onaVar, paddingTop2, (byte) 2));
                    }
                }
                if (onaVar != null && onaVar.s != null) {
                    uoaVar.I1(onaVar);
                }
            }
        }
        ul3 ul3Var = uoaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(uoaVar.O1);
        }
    }
}
