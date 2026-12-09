package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ki3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public hf9 d;
    public t3a e;
    public int f;
    public final li3 h;

    public ki3(li3 li3Var, Context context) {
        super(context);
        this.h = li3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        ki3 ki3Var;
        super.setTranslationX(f);
        li3 li3Var = this.h;
        ki3[] ki3VarArr = li3Var.f;
        if (li3Var.n && (ki3Var = ki3VarArr[0]) == this) {
            li3Var.e.i(Math.abs(ki3Var.getTranslationX()) / ki3VarArr[0].getMeasuredWidth(), ki3VarArr[1].f);
        }
    }
}
