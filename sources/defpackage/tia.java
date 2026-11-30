package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class tia extends mx8 {
    public final sla x;

    public tia(sla slaVar, Context context, h8b h8bVar, sia siaVar) {
        super(context, h8bVar, siaVar);
        this.x = slaVar;
    }

    @Override
    public final void b() {
        xia xiaVar;
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        sla slaVar = this.x;
        nka[] nkaVarArr = slaVar.n0;
        if (nkaVarArr != null) {
            for (nka nkaVar : nkaVarArr) {
                if (nkaVar != null && (xiaVar = nkaVar.h) != null) {
                    int paddingTop = xiaVar.getPaddingTop();
                    xia xiaVar2 = nkaVar.h;
                    int paddingLeft = xiaVar2.getPaddingLeft();
                    int T = slaVar.T(nkaVar.F);
                    int paddingRight = nkaVar.h.getPaddingRight();
                    xia xiaVar3 = nkaVar.h;
                    int S = slaVar.S(slaVar.s0());
                    xiaVar3.i3 = S;
                    xiaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - nkaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        gl.K(nkaVar.h, new vha(nkaVar, paddingTop2, (byte) 2));
                    }
                }
                if (nkaVar != null && nkaVar.s != null) {
                    slaVar.I1(nkaVar);
                }
            }
        }
        gk3 gk3Var = slaVar.S0;
        if (gk3Var != null) {
            gk3Var.setTranslationY(slaVar.O1);
        }
    }
}
