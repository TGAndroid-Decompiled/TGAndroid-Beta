package defpackage;

import android.view.MotionEvent;
public final class t45 {
    public final byte a;
    public final fu b;

    public t45(fu fuVar, byte b) {
        this.a = b;
        this.b = fuVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        fu fuVar = this.b;
        switch (b) {
            case 0:
                return fuVar.c(motionEvent);
            default:
                return fuVar.d(motionEvent);
        }
    }
}
