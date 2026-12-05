package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;
public final class gp4 extends ImageButton {
    public final lp4 a;

    public gp4(lp4 lp4Var, Context context) {
        super(context);
        this.a = lp4Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
