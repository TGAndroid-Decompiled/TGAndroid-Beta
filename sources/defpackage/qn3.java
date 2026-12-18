package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qn3 extends zl3 {
    public final bp3 S0;

    public qn3(bp3 bp3Var, Context context, bp3 bp3Var2, int i, int i2) {
        super(context, bp3Var2, i, i2);
        this.S0 = bp3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        if (!aVar.B() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
