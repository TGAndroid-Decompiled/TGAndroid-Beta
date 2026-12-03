package defpackage;

import android.view.MotionEvent;
public final class j45 {
    public final byte a;
    public final eu b;

    public j45(eu euVar, byte b) {
        this.a = b;
        this.b = euVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        eu euVar = this.b;
        switch (b) {
            case 0:
                return euVar.c(motionEvent);
            default:
                return euVar.d(motionEvent);
        }
    }
}
