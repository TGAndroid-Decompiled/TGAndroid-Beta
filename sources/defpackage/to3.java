package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class to3 extends cn3 {
    public final eq3 S0;

    public to3(eq3 eq3Var, Context context, eq3 eq3Var2, int i, int i2) {
        super(context, eq3Var2, i, i2);
        this.S0 = eq3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        if (!aVar.E() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
