package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class nq8 extends FrameLayout {
    public gq8 a;
    public FrameLayout b;
    public a c;
    public uo9 d;
    public int e;
    public final oq8 f;

    public nq8(oq8 oq8Var, Context context) {
        super(context);
        this.f = oq8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        nq8 nq8Var;
        super.setTranslationX(f);
        oq8 oq8Var = this.f;
        nq8[] nq8VarArr = oq8Var.n;
        if (oq8Var.s && (nq8Var = nq8VarArr[0]) == this) {
            oq8Var.h.j(Math.abs(nq8Var.getTranslationX()) / nq8VarArr[0].getMeasuredWidth(), nq8VarArr[1].e);
        }
    }
}
