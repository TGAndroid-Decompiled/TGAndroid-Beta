package defpackage;

import android.view.MotionEvent;
public final class d65 {
    public final byte a;
    public final pu b;

    public d65(pu puVar, byte b) {
        this.a = b;
        this.b = puVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        pu puVar = this.b;
        switch (b) {
            case 0:
                return puVar.c(motionEvent);
            default:
                return puVar.d(motionEvent);
        }
    }
}
