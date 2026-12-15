package defpackage;

import android.view.MotionEvent;
public final class v65 {
    public final byte a;
    public final m7a b;

    public v65(m7a m7aVar, byte b) {
        this.a = b;
        this.b = m7aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        m7a m7aVar = this.b;
        switch (b) {
            case 0:
                return m7aVar.c(motionEvent);
            default:
                return m7aVar.d(motionEvent);
        }
    }
}
