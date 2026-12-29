package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class rl3 extends ak3 {
    public final an3 S0;

    public rl3(an3 an3Var, Context context, an3 an3Var2, int i, int i2) {
        super(context, an3Var2, i, i2);
        this.S0 = an3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        if (!aVar.D() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
