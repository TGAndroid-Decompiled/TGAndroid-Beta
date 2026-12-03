package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class re8 extends FrameLayout {
    public ke8 a;
    public FrameLayout b;
    public a c;
    public mc9 d;
    public int e;
    public final se8 f;

    public re8(se8 se8Var, Context context) {
        super(context);
        this.f = se8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        re8 re8Var;
        super.setTranslationX(f);
        se8 se8Var = this.f;
        re8[] re8VarArr = se8Var.n;
        if (se8Var.s && (re8Var = re8VarArr[0]) == this) {
            se8Var.h.i(Math.abs(re8Var.getTranslationX()) / re8VarArr[0].getMeasuredWidth(), re8VarArr[1].e);
        }
    }
}
