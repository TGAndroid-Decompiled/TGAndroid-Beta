package defpackage;

import android.view.MotionEvent;
public final class s55 {
    public final byte a;
    public final o2a b;

    public s55(o2a o2aVar, byte b) {
        this.a = b;
        this.b = o2aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        o2a o2aVar = this.b;
        switch (b) {
            case 0:
                return o2aVar.c(motionEvent);
            default:
                return o2aVar.d(motionEvent);
        }
    }
}
