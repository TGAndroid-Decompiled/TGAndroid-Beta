package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class rj8 extends FrameLayout {
    public kj8 a;
    public FrameLayout b;
    public a c;
    public ch9 d;
    public int e;
    public final sj8 f;

    public rj8(sj8 sj8Var, Context context) {
        super(context);
        this.f = sj8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        rj8 rj8Var;
        super.setTranslationX(f);
        sj8 sj8Var = this.f;
        rj8[] rj8VarArr = sj8Var.n;
        if (sj8Var.s && (rj8Var = rj8VarArr[0]) == this) {
            sj8Var.h.j(Math.abs(rj8Var.getTranslationX()) / rj8VarArr[0].getMeasuredWidth(), rj8VarArr[1].e);
        }
    }
}
