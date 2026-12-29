package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class gqa extends p59 {
    public final nsa y;

    public gqa(nsa nsaVar, Context context, lfb lfbVar, zzf zzfVar, ule uleVar) {
        super(context, lfbVar, zzfVar, uleVar);
        this.y = nsaVar;
    }

    @Override
    public final void c() {
        kqa kqaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        nsa nsaVar = this.y;
        lra[] lraVarArr = nsaVar.b0;
        if (lraVarArr != null) {
            for (lra lraVar : lraVarArr) {
                if (lraVar != null && (kqaVar = lraVar.h) != null) {
                    int paddingTop = kqaVar.getPaddingTop();
                    kqa kqaVar2 = lraVar.h;
                    int paddingLeft = kqaVar2.getPaddingLeft();
                    int V = nsaVar.V(lraVar.y);
                    int paddingRight = lraVar.h.getPaddingRight();
                    kqa kqaVar3 = lraVar.h;
                    int U = nsaVar.U(nsaVar.z0());
                    kqaVar3.l3 = U;
                    kqaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - lraVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        nm.K(lraVar.h, new lpa(lraVar, paddingTop2, (byte) 2));
                    }
                }
                if (lraVar != null && lraVar.n != null) {
                    nsaVar.O1(lraVar);
                }
            }
        }
        dn3 dn3Var = nsaVar.G0;
        if (dn3Var != null) {
            dn3Var.setTranslationY(nsaVar.B1);
        }
    }
}
