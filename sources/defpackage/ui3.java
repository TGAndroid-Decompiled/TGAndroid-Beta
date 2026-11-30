package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ui3 extends bh3 {
    public final gk3 P0;

    public ui3(gk3 gk3Var, Context context, gk3 gk3Var2, int i, int i2) {
        super(context, gk3Var2, i, i2);
        this.P0 = gk3Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        if (!aVar.y() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
