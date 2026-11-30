package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class jg3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public l99 d;
    public ry9 e;
    public int f;
    public final kg3 h;

    public jg3(kg3 kg3Var, Context context) {
        super(context);
        this.h = kg3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        jg3 jg3Var;
        super.setTranslationX(f);
        kg3 kg3Var = this.h;
        jg3[] jg3VarArr = kg3Var.f;
        if (kg3Var.n && (jg3Var = jg3VarArr[0]) == this) {
            kg3Var.e.i(Math.abs(jg3Var.getTranslationX()) / jg3VarArr[0].getMeasuredWidth(), jg3VarArr[1].f);
        }
    }
}
