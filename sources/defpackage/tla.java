package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class tla extends p09 {
    public final toa x;

    public tla(toa toaVar, Context context, lbb lbbVar, sla slaVar) {
        super(context, lbbVar, slaVar);
        this.x = toaVar;
    }

    @Override
    public final void b() {
        xla xlaVar;
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        toa toaVar = this.x;
        nna[] nnaVarArr = toaVar.n0;
        if (nnaVarArr != null) {
            for (nna nnaVar : nnaVarArr) {
                if (nnaVar != null && (xlaVar = nnaVar.h) != null) {
                    int paddingTop = xlaVar.getPaddingTop();
                    xla xlaVar2 = nnaVar.h;
                    int paddingLeft = xlaVar2.getPaddingLeft();
                    int T = toaVar.T(nnaVar.F);
                    int paddingRight = nnaVar.h.getPaddingRight();
                    xla xlaVar3 = nnaVar.h;
                    int S = toaVar.S(toaVar.s0());
                    xlaVar3.i3 = S;
                    xlaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - nnaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        ol.K(nnaVar.h, new xka(nnaVar, paddingTop2, (byte) 2));
                    }
                }
                if (nnaVar != null && nnaVar.s != null) {
                    toaVar.I1(nnaVar);
                }
            }
        }
        ul3 ul3Var = toaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(toaVar.O1);
        }
    }
}
