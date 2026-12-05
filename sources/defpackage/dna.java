package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class dna extends x19 {
    public final bqa y;

    public dna(bqa bqaVar, Context context, bdb bdbVar, cna cnaVar) {
        super(context, bdbVar, cnaVar);
        this.y = bqaVar;
    }

    @Override
    public final void c() {
        hna hnaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        bqa bqaVar = this.y;
        xoa[] xoaVarArr = bqaVar.n0;
        if (xoaVarArr != null) {
            for (xoa xoaVar : xoaVarArr) {
                if (xoaVar != null && (hnaVar = xoaVar.h) != null) {
                    int paddingTop = hnaVar.getPaddingTop();
                    hna hnaVar2 = xoaVar.h;
                    int paddingLeft = hnaVar2.getPaddingLeft();
                    int V = bqaVar.V(xoaVar.F);
                    int paddingRight = xoaVar.h.getPaddingRight();
                    hna hnaVar3 = xoaVar.h;
                    int U = bqaVar.U(bqaVar.w0());
                    hnaVar3.i3 = U;
                    hnaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - xoaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        pl.K(xoaVar.h, new fma(xoaVar, paddingTop2, (byte) 2));
                    }
                }
                if (xoaVar != null && xoaVar.s != null) {
                    bqaVar.N1(xoaVar);
                }
            }
        }
        ul3 ul3Var = bqaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(bqaVar.Q1);
        }
    }
}
