package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class di8 extends FrameLayout {
    public wh8 a;
    public FrameLayout b;
    public a c;
    public ag9 d;
    public int e;
    public final ei8 f;

    public di8(ei8 ei8Var, Context context) {
        super(context);
        this.f = ei8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        di8 di8Var;
        super.setTranslationX(f);
        ei8 ei8Var = this.f;
        di8[] di8VarArr = ei8Var.n;
        if (ei8Var.s && (di8Var = di8VarArr[0]) == this) {
            ei8Var.h.j(Math.abs(di8Var.getTranslationX()) / di8VarArr[0].getMeasuredWidth(), di8VarArr[1].e);
        }
    }
}
