package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class pna extends g29 {
    public final oqa y;

    public pna(oqa oqaVar, Context context, kdb kdbVar, ona onaVar, nvb nvbVar) {
        super(context, kdbVar, onaVar, nvbVar);
        this.y = oqaVar;
    }

    @Override
    public final void c() {
        tna tnaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        oqa oqaVar = this.y;
        jpa[] jpaVarArr = oqaVar.n0;
        if (jpaVarArr != null) {
            for (jpa jpaVar : jpaVarArr) {
                if (jpaVar != null && (tnaVar = jpaVar.h) != null) {
                    int paddingTop = tnaVar.getPaddingTop();
                    tna tnaVar2 = jpaVar.h;
                    int paddingLeft = tnaVar2.getPaddingLeft();
                    int V = oqaVar.V(jpaVar.F);
                    int paddingRight = jpaVar.h.getPaddingRight();
                    tna tnaVar3 = jpaVar.h;
                    int U = oqaVar.U(oqaVar.w0());
                    tnaVar3.j3 = U;
                    tnaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - jpaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        ul.K(jpaVar.h, new rma(jpaVar, paddingTop2, (byte) 2));
                    }
                }
                if (jpaVar != null && jpaVar.s != null) {
                    oqaVar.N1(jpaVar);
                }
            }
        }
        am3 am3Var = oqaVar.S0;
        if (am3Var != null) {
            am3Var.setTranslationY(oqaVar.Q1);
        }
    }
}
