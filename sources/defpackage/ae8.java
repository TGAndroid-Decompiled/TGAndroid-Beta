package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ae8 extends FrameLayout {
    public td8 a;
    public FrameLayout b;
    public a c;
    public tb9 d;
    public int e;
    public final be8 f;

    public ae8(be8 be8Var, Context context) {
        super(context);
        this.f = be8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        ae8 ae8Var;
        super.setTranslationX(f);
        be8 be8Var = this.f;
        ae8[] ae8VarArr = be8Var.n;
        if (be8Var.s && (ae8Var = ae8VarArr[0]) == this) {
            be8Var.h.i(Math.abs(ae8Var.getTranslationX()) / ae8VarArr[0].getMeasuredWidth(), ae8VarArr[1].e);
        }
    }
}
