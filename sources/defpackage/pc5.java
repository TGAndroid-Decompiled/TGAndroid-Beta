package defpackage;

import android.view.MotionEvent;
public final class pc5 {
    public final byte a;
    public final pga b;

    public pc5(pga pgaVar, byte b) {
        this.a = b;
        this.b = pgaVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        pga pgaVar = this.b;
        switch (b) {
            case 0:
                return pgaVar.c(motionEvent);
            default:
                return pgaVar.d(motionEvent);
        }
    }
}
