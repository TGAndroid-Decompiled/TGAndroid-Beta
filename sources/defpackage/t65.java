package defpackage;

import android.view.MotionEvent;
public final class t65 {
    public final byte a;
    public final j7a b;

    public t65(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 0:
                return j7aVar.c(motionEvent);
            default:
                return j7aVar.d(motionEvent);
        }
    }
}
