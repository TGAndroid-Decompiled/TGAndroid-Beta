package defpackage;

import android.view.MotionEvent;
public final class g75 {
    public final byte a;
    public final k9a b;

    public g75(k9a k9aVar, byte b) {
        this.a = b;
        this.b = k9aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        k9a k9aVar = this.b;
        switch (b) {
            case 0:
                return k9aVar.c(motionEvent);
            default:
                return k9aVar.d(motionEvent);
        }
    }
}
