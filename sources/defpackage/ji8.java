package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ji8 extends FrameLayout {
    public ci8 a;
    public FrameLayout b;
    public a c;
    public gg9 d;
    public int e;
    public final ki8 f;

    public ji8(ki8 ki8Var, Context context) {
        super(context);
        this.f = ki8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        ji8 ji8Var;
        super.setTranslationX(f);
        ki8 ki8Var = this.f;
        ji8[] ji8VarArr = ki8Var.n;
        if (ki8Var.s && (ji8Var = ji8VarArr[0]) == this) {
            ki8Var.h.j(Math.abs(ji8Var.getTranslationX()) / ji8VarArr[0].getMeasuredWidth(), ji8VarArr[1].e);
        }
    }
}
