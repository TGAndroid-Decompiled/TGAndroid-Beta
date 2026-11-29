package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pj3 extends yh3 {
    public final bl3 P0;

    public pj3(bl3 bl3Var, Context context, bl3 bl3Var2, int i, int i2) {
        super(context, bl3Var2, i, i2);
        this.P0 = bl3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        if (!aVar.z() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
