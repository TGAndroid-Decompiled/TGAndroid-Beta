package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class atf extends ep3 {
    public final btf P;

    public atf(btf btfVar, Context context) {
        super(context);
        this.P = btfVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.P.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
