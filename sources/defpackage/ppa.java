package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class ppa extends l49 {
    public final qsa y;

    public ppa(qsa qsaVar, Context context, qfb qfbVar, opa opaVar, yxb yxbVar) {
        super(context, qfbVar, opaVar, yxbVar);
        this.y = qsaVar;
    }

    @Override
    public final void c() {
        tpa tpaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        qsa qsaVar = this.y;
        kra[] kraVarArr = qsaVar.n0;
        if (kraVarArr != null) {
            for (kra kraVar : kraVarArr) {
                if (kraVar != null && (tpaVar = kraVar.h) != null) {
                    int paddingTop = tpaVar.getPaddingTop();
                    tpa tpaVar2 = kraVar.h;
                    int paddingLeft = tpaVar2.getPaddingLeft();
                    int V = qsaVar.V(kraVar.F);
                    int paddingRight = kraVar.h.getPaddingRight();
                    tpa tpaVar3 = kraVar.h;
                    int U = qsaVar.U(qsaVar.w0());
                    tpaVar3.j3 = U;
                    tpaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - kraVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        bm.K(kraVar.h, new soa(kraVar, paddingTop2, (byte) 2));
                    }
                }
                if (kraVar != null && kraVar.s != null) {
                    qsaVar.N1(kraVar);
                }
            }
        }
        rm3 rm3Var = qsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(qsaVar.Q1);
        }
    }
}
