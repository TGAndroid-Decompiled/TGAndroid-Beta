package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class gza extends xc9 {
    public final a2b y;

    public gza(a2b a2bVar, Context context, ipb ipbVar, fza fzaVar, h8c h8cVar) {
        super(context, ipbVar, fzaVar, h8cVar);
        this.y = a2bVar;
    }

    @Override
    public final void c() {
        kza kzaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        a2b a2bVar = this.y;
        w0b[] w0bVarArr = a2bVar.b0;
        if (w0bVarArr != null) {
            for (w0b w0bVar : w0bVarArr) {
                if (w0bVar != null && (kzaVar = w0bVar.h) != null) {
                    int paddingTop = kzaVar.getPaddingTop();
                    kza kzaVar2 = w0bVar.h;
                    int paddingLeft = kzaVar2.getPaddingLeft();
                    int U = a2bVar.U(w0bVar.y);
                    int paddingRight = w0bVar.h.getPaddingRight();
                    kza kzaVar3 = w0bVar.h;
                    int T = a2bVar.T(a2bVar.y0());
                    kzaVar3.l3 = T;
                    kzaVar2.setPadding(paddingLeft, U, paddingRight, T);
                    int paddingTop2 = paddingTop - w0bVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        cn.K(w0bVar.h, new kya(w0bVar, paddingTop2, (byte) 2));
                    }
                }
                if (w0bVar != null && w0bVar.n != null) {
                    a2bVar.N1(w0bVar);
                }
            }
        }
        jq3 jq3Var = a2bVar.G0;
        if (jq3Var != null) {
            jq3Var.setTranslationY(a2bVar.B1);
        }
    }
}
