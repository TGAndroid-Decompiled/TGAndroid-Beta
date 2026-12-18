package defpackage;

import android.view.MotionEvent;
public final class mb5 {
    public final byte a;
    public final gfa b;

    public mb5(gfa gfaVar, byte b) {
        this.a = b;
        this.b = gfaVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        gfa gfaVar = this.b;
        switch (b) {
            case 0:
                return gfaVar.c(motionEvent);
            default:
                return gfaVar.d(motionEvent);
        }
    }
}
