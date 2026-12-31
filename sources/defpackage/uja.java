package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class uja extends j09 {
    public final tla y;

    public uja(tla tlaVar, Context context, h8b h8bVar, sca scaVar, wue wueVar) {
        super(context, h8bVar, scaVar, wueVar);
        this.y = tlaVar;
    }

    @Override
    public final void c() {
        yja yjaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        tla tlaVar = this.y;
        wka[] wkaVarArr = tlaVar.b0;
        if (wkaVarArr != null) {
            for (wka wkaVar : wkaVarArr) {
                if (wkaVar != null && (yjaVar = wkaVar.h) != null) {
                    int paddingTop = yjaVar.getPaddingTop();
                    yja yjaVar2 = wkaVar.h;
                    int paddingLeft = yjaVar2.getPaddingLeft();
                    int V = tlaVar.V(wkaVar.y);
                    int paddingRight = wkaVar.h.getPaddingRight();
                    yja yjaVar3 = wkaVar.h;
                    int U = tlaVar.U(tlaVar.z0());
                    yjaVar3.l3 = U;
                    yjaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - wkaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        pm.K(wkaVar.h, new zia(wkaVar, paddingTop2, (byte) 2));
                    }
                }
                if (wkaVar != null && wkaVar.n != null) {
                    tlaVar.O1(wkaVar);
                }
            }
        }
        ml3 ml3Var = tlaVar.G0;
        if (ml3Var != null) {
            ml3Var.setTranslationY(tlaVar.B1);
        }
    }
}
