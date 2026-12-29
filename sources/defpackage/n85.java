package defpackage;

import android.view.MotionEvent;
public final class n85 {
    public final byte a;
    public final p8a b;

    public n85(p8a p8aVar, byte b) {
        this.a = b;
        this.b = p8aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        p8a p8aVar = this.b;
        switch (b) {
            case 0:
                return p8aVar.c(motionEvent);
            default:
                return p8aVar.d(motionEvent);
        }
    }
}
