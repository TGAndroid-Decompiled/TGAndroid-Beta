package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pk3 extends yi3 {
    public final am3 P0;

    public pk3(am3 am3Var, Context context, am3 am3Var2, int i, int i2) {
        super(context, am3Var2, i, i2);
        this.P0 = am3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        if (!aVar.C() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
