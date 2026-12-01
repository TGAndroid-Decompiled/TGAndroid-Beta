package defpackage;

import android.view.MotionEvent;
public final class p35 {
    public final byte a;
    public final rt b;

    public p35(rt rtVar, byte b) {
        this.a = b;
        this.b = rtVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        rt rtVar = this.b;
        switch (b) {
            case 0:
                return rtVar.c(motionEvent);
            default:
                return rtVar.d(motionEvent);
        }
    }
}
