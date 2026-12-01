package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class cla extends vz8 {
    public final coa x;

    public cla(coa coaVar, Context context, pab pabVar, bla blaVar) {
        super(context, pabVar, blaVar);
        this.x = coaVar;
    }

    @Override
    public final void b() {
        gla glaVar;
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        coa coaVar = this.x;
        wma[] wmaVarArr = coaVar.n0;
        if (wmaVarArr != null) {
            for (wma wmaVar : wmaVarArr) {
                if (wmaVar != null && (glaVar = wmaVar.h) != null) {
                    int paddingTop = glaVar.getPaddingTop();
                    gla glaVar2 = wmaVar.h;
                    int paddingLeft = glaVar2.getPaddingLeft();
                    int T = coaVar.T(wmaVar.F);
                    int paddingRight = wmaVar.h.getPaddingRight();
                    gla glaVar3 = wmaVar.h;
                    int S = coaVar.S(coaVar.s0());
                    glaVar3.i3 = S;
                    glaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - wmaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        gl.K(wmaVar.h, new dka(wmaVar, paddingTop2, (byte) 2));
                    }
                }
                if (wmaVar != null && wmaVar.s != null) {
                    coaVar.I1(wmaVar);
                }
            }
        }
        bl3 bl3Var = coaVar.S0;
        if (bl3Var != null) {
            bl3Var.setTranslationY(coaVar.O1);
        }
    }
}
