package defpackage;

import android.view.MotionEvent;
public final class m85 {
    public final byte a;
    public final u6a b;

    public m85(u6a u6aVar, byte b) {
        this.a = b;
        this.b = u6aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                return u6aVar.c(motionEvent);
            default:
                return u6aVar.d(motionEvent);
        }
    }
}
