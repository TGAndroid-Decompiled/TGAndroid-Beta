package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class e3b extends LinearLayout {
    public final byte a;
    public final v4b b;

    public e3b(v4b v4bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (!v4bVar.c3.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!v4bVar.c3.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!v4bVar.c3.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!v4bVar.c3.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}
