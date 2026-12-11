package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ji3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public ye9 d;
    public k3a e;
    public int f;
    public final ki3 h;

    public ji3(ki3 ki3Var, Context context) {
        super(context);
        this.h = ki3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        ji3 ji3Var;
        super.setTranslationX(f);
        ki3 ki3Var = this.h;
        ji3[] ji3VarArr = ki3Var.f;
        if (ki3Var.n && (ji3Var = ji3VarArr[0]) == this) {
            ki3Var.e.j(Math.abs(ji3Var.getTranslationX()) / ji3VarArr[0].getMeasuredWidth(), ji3VarArr[1].f);
        }
    }
}
