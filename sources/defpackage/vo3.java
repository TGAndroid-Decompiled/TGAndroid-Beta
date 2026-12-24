package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class vo3 extends en3 {
    public final gq3 S0;

    public vo3(gq3 gq3Var, Context context, gq3 gq3Var2, int i, int i2) {
        super(context, gq3Var2, i, i2);
        this.S0 = gq3Var;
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
