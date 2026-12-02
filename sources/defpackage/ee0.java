package defpackage;

import android.window.BackEvent;
public final class ee0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public ee0(BackEvent backEvent) {
        lo loVar = lo.a;
        float d = loVar.d(backEvent);
        float e = loVar.e(backEvent);
        float b = loVar.b(backEvent);
        int c = loVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
