package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class qpa extends m49 {
    public final rsa y;

    public qpa(rsa rsaVar, Context context, rfb rfbVar, ppa ppaVar, ayb aybVar) {
        super(context, rfbVar, ppaVar, aybVar);
        this.y = rsaVar;
    }

    @Override
    public final void c() {
        upa upaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        rsa rsaVar = this.y;
        lra[] lraVarArr = rsaVar.n0;
        if (lraVarArr != null) {
            for (lra lraVar : lraVarArr) {
                if (lraVar != null && (upaVar = lraVar.h) != null) {
                    int paddingTop = upaVar.getPaddingTop();
                    upa upaVar2 = lraVar.h;
                    int paddingLeft = upaVar2.getPaddingLeft();
                    int V = rsaVar.V(lraVar.F);
                    int paddingRight = lraVar.h.getPaddingRight();
                    upa upaVar3 = lraVar.h;
                    int U = rsaVar.U(rsaVar.w0());
                    upaVar3.j3 = U;
                    upaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - lraVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        bm.K(lraVar.h, new toa(lraVar, paddingTop2, (byte) 2));
                    }
                }
                if (lraVar != null && lraVar.s != null) {
                    rsaVar.N1(lraVar);
                }
            }
        }
        rm3 rm3Var = rsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(rsaVar.Q1);
        }
    }
}
