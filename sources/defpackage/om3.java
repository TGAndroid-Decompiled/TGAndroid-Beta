package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class om3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public uo9 d;
    public bea e;
    public int f;
    public final pm3 h;

    public om3(pm3 pm3Var, Context context) {
        super(context);
        this.h = pm3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        om3 om3Var;
        super.setTranslationX(f);
        pm3 pm3Var = this.h;
        om3[] om3VarArr = pm3Var.f;
        if (pm3Var.n && (om3Var = om3VarArr[0]) == this) {
            pm3Var.e.j(Math.abs(om3Var.getTranslationX()) / om3VarArr[0].getMeasuredWidth(), om3VarArr[1].f);
        }
    }
}
