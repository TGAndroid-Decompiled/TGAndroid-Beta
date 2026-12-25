package defpackage;

import android.view.MotionEvent;
public final class sc5 {
    public final byte a;
    public final xfa b;

    public sc5(xfa xfaVar, byte b) {
        this.a = b;
        this.b = xfaVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        xfa xfaVar = this.b;
        switch (b) {
            case 0:
                return xfaVar.c(motionEvent);
            default:
                return xfaVar.d(motionEvent);
        }
    }
}
