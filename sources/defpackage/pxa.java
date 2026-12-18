package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class pxa extends gb9 {
    public final m0b y;

    public pxa(m0b m0bVar, Context context, knb knbVar, oxa oxaVar, f6c f6cVar) {
        super(context, knbVar, oxaVar, f6cVar);
        this.y = m0bVar;
    }

    @Override
    public final void c() {
        txa txaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        m0b m0bVar = this.y;
        hza[] hzaVarArr = m0bVar.b0;
        if (hzaVarArr != null) {
            for (hza hzaVar : hzaVarArr) {
                if (hzaVar != null && (txaVar = hzaVar.h) != null) {
                    int paddingTop = txaVar.getPaddingTop();
                    txa txaVar2 = hzaVar.h;
                    int paddingLeft = txaVar2.getPaddingLeft();
                    int T = m0bVar.T(hzaVar.y);
                    int paddingRight = hzaVar.h.getPaddingRight();
                    txa txaVar3 = hzaVar.h;
                    int S = m0bVar.S(m0bVar.x0());
                    txaVar3.m3 = S;
                    txaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - hzaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        cm.K(hzaVar.h, new twa(hzaVar, paddingTop2, (byte) 2));
                    }
                }
                if (hzaVar != null && hzaVar.n != null) {
                    m0bVar.M1(hzaVar);
                }
            }
        }
        ep3 ep3Var = m0bVar.G0;
        if (ep3Var != null) {
            ep3Var.setTranslationY(m0bVar.z1);
        }
    }
}
