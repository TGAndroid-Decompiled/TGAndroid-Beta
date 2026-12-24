package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;
public final class av4 extends ImageButton {
    public final fv4 a;

    public av4(fv4 fv4Var, Context context) {
        super(context);
        this.a = fv4Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
