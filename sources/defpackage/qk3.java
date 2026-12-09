package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qk3 extends zi3 {
    public final bm3 P0;

    public qk3(bm3 bm3Var, Context context, bm3 bm3Var2, int i, int i2) {
        super(context, bm3Var2, i, i2);
        this.P0 = bm3Var;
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
