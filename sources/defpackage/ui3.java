package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ui3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public bi9 d;
    public r6a e;
    public int f;
    public final vi3 h;

    public ui3(vi3 vi3Var, Context context) {
        super(context);
        this.h = vi3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        ui3 ui3Var;
        super.setTranslationX(f);
        vi3 vi3Var = this.h;
        ui3[] ui3VarArr = vi3Var.f;
        if (vi3Var.n && (ui3Var = ui3VarArr[0]) == this) {
            vi3Var.e.j(Math.abs(ui3Var.getTranslationX()) / ui3VarArr[0].getMeasuredWidth(), ui3VarArr[1].f);
        }
    }
}
