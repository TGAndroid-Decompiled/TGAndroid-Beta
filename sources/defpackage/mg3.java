package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class mg3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public ra9 d;
    public yz9 e;
    public int f;
    public final ng3 h;

    public mg3(ng3 ng3Var, Context context) {
        super(context);
        this.h = ng3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        mg3 mg3Var;
        super.setTranslationX(f);
        ng3 ng3Var = this.h;
        mg3[] mg3VarArr = ng3Var.f;
        if (ng3Var.n && (mg3Var = mg3VarArr[0]) == this) {
            ng3Var.e.i(Math.abs(mg3Var.getTranslationX()) / mg3VarArr[0].getMeasuredWidth(), mg3VarArr[1].f);
        }
    }
}
