package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class aja extends vx8 {
    public final zla x;

    public aja(zla zlaVar, Context context, o8b o8bVar, zia ziaVar) {
        super(context, o8bVar, ziaVar);
        this.x = zlaVar;
    }

    @Override
    public final void b() {
        eja ejaVar;
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        zla zlaVar = this.x;
        uka[] ukaVarArr = zlaVar.n0;
        if (ukaVarArr != null) {
            for (uka ukaVar : ukaVarArr) {
                if (ukaVar != null && (ejaVar = ukaVar.h) != null) {
                    int paddingTop = ejaVar.getPaddingTop();
                    eja ejaVar2 = ukaVar.h;
                    int paddingLeft = ejaVar2.getPaddingLeft();
                    int T = zlaVar.T(ukaVar.F);
                    int paddingRight = ukaVar.h.getPaddingRight();
                    eja ejaVar3 = ukaVar.h;
                    int S = zlaVar.S(zlaVar.s0());
                    ejaVar3.i3 = S;
                    ejaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - ukaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        hm.J(ukaVar.h, new dia(ukaVar, paddingTop2, (byte) 2));
                    }
                }
                if (ukaVar != null && ukaVar.s != null) {
                    zlaVar.I1(ukaVar);
                }
            }
        }
        el3 el3Var = zlaVar.S0;
        if (el3Var != null) {
            el3Var.setTranslationY(zlaVar.O1);
        }
    }
}
