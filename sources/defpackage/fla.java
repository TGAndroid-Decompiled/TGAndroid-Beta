package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class fla extends zz8 {
    public final foa x;

    public fla(foa foaVar, Context context, tab tabVar, ela elaVar) {
        super(context, tabVar, elaVar);
        this.x = foaVar;
    }

    @Override
    public final void b() {
        jla jlaVar;
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        foa foaVar = this.x;
        zma[] zmaVarArr = foaVar.n0;
        if (zmaVarArr != null) {
            for (zma zmaVar : zmaVarArr) {
                if (zmaVar != null && (jlaVar = zmaVar.h) != null) {
                    int paddingTop = jlaVar.getPaddingTop();
                    jla jlaVar2 = zmaVar.h;
                    int paddingLeft = jlaVar2.getPaddingLeft();
                    int T = foaVar.T(zmaVar.F);
                    int paddingRight = zmaVar.h.getPaddingRight();
                    jla jlaVar3 = zmaVar.h;
                    int S = foaVar.S(foaVar.s0());
                    jlaVar3.i3 = S;
                    jlaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - zmaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        gl.K(zmaVar.h, new ika(zmaVar, paddingTop2, (byte) 2));
                    }
                }
                if (zmaVar != null && zmaVar.s != null) {
                    foaVar.I1(zmaVar);
                }
            }
        }
        bl3 bl3Var = foaVar.S0;
        if (bl3Var != null) {
            bl3Var.setTranslationY(foaVar.O1);
        }
    }
}
