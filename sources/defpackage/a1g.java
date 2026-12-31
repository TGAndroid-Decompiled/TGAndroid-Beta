package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class a1g extends on3 {
    public final b1g P;

    public a1g(b1g b1gVar, Context context) {
        super(context);
        this.P = b1gVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.P.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
