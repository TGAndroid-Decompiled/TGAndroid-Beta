package defpackage;

import android.view.MotionEvent;
public final class d65 {
    public final byte a;
    public final f6a b;

    public d65(f6a f6aVar, byte b) {
        this.a = b;
        this.b = f6aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        f6a f6aVar = this.b;
        switch (b) {
            case 0:
                return f6aVar.c(motionEvent);
            default:
                return f6aVar.d(motionEvent);
        }
    }
}
