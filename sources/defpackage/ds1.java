package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ds1 extends z3c {
    public final bw1 e;

    public ds1(bw1 bw1Var, Context context, int i, rtb rtbVar) {
        super(i, rtbVar, context);
        this.e = bw1Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            bw1 bw1Var = this.e;
            aVar = ((e) bw1Var).actionBar;
            if (!aVar.B() && !bw1Var.b8()) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        return false;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
