package defpackage;

import android.window.BackEvent;
public final class bg0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public bg0(BackEvent backEvent) {
        aq aqVar = aq.a;
        float d = aqVar.d(backEvent);
        float e = aqVar.e(backEvent);
        float b = aqVar.b(backEvent);
        int c = aqVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
