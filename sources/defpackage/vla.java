package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class vla extends q09 {
    public final uoa y;

    public vla(uoa uoaVar, Context context, mbb mbbVar, ula ulaVar) {
        super(context, mbbVar, ulaVar);
        this.y = uoaVar;
    }

    @Override
    public final void c() {
        zla zlaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        uoa uoaVar = this.y;
        pna[] pnaVarArr = uoaVar.n0;
        if (pnaVarArr != null) {
            for (pna pnaVar : pnaVarArr) {
                if (pnaVar != null && (zlaVar = pnaVar.h) != null) {
                    int paddingTop = zlaVar.getPaddingTop();
                    zla zlaVar2 = pnaVar.h;
                    int paddingLeft = zlaVar2.getPaddingLeft();
                    int V = uoaVar.V(pnaVar.F);
                    int paddingRight = pnaVar.h.getPaddingRight();
                    zla zlaVar3 = pnaVar.h;
                    int U = uoaVar.U(uoaVar.w0());
                    zlaVar3.i3 = U;
                    zlaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - pnaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        pl.K(pnaVar.h, new yka(pnaVar, paddingTop2, (byte) 2));
                    }
                }
                if (pnaVar != null && pnaVar.s != null) {
                    uoaVar.N1(pnaVar);
                }
            }
        }
        vl3 vl3Var = uoaVar.S0;
        if (vl3Var != null) {
            vl3Var.setTranslationY(uoaVar.Q1);
        }
    }
}
