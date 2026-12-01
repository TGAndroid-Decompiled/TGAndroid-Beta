package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fh3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public tb9 d;
    public b1a e;
    public int f;
    public final gh3 h;

    public fh3(gh3 gh3Var, Context context) {
        super(context);
        this.h = gh3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        fh3 fh3Var;
        super.setTranslationX(f);
        gh3 gh3Var = this.h;
        fh3[] fh3VarArr = gh3Var.f;
        if (gh3Var.n && (fh3Var = fh3VarArr[0]) == this) {
            gh3Var.e.i(Math.abs(fh3Var.getTranslationX()) / fh3VarArr[0].getMeasuredWidth(), fh3VarArr[1].f);
        }
    }
}
