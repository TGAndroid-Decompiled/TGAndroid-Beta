package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class mpa extends i49 {
    public final nsa y;

    public mpa(nsa nsaVar, Context context, nfb nfbVar, lpa lpaVar, rxb rxbVar) {
        super(context, nfbVar, lpaVar, rxbVar);
        this.y = nsaVar;
    }

    @Override
    public final void c() {
        qpa qpaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        nsa nsaVar = this.y;
        gra[] graVarArr = nsaVar.n0;
        if (graVarArr != null) {
            for (gra graVar : graVarArr) {
                if (graVar != null && (qpaVar = graVar.h) != null) {
                    int paddingTop = qpaVar.getPaddingTop();
                    qpa qpaVar2 = graVar.h;
                    int paddingLeft = qpaVar2.getPaddingLeft();
                    int V = nsaVar.V(graVar.F);
                    int paddingRight = graVar.h.getPaddingRight();
                    qpa qpaVar3 = graVar.h;
                    int U = nsaVar.U(nsaVar.w0());
                    qpaVar3.j3 = U;
                    qpaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - graVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        bm.K(graVar.h, new poa(graVar, paddingTop2, (byte) 2));
                    }
                }
                if (graVar != null && graVar.s != null) {
                    nsaVar.N1(graVar);
                }
            }
        }
        qm3 qm3Var = nsaVar.S0;
        if (qm3Var != null) {
            qm3Var.setTranslationY(nsaVar.Q1);
        }
    }
}
