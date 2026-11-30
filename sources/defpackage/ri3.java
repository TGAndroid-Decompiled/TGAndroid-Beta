package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ri3 extends yg3 {
    public final dk3 P0;

    public ri3(dk3 dk3Var, Context context, dk3 dk3Var2, int i, int i2) {
        super(context, dk3Var2, i, i2);
        this.P0 = dk3Var;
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
