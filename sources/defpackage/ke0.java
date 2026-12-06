package defpackage;

import android.window.BackEvent;
public final class ke0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public ke0(BackEvent backEvent) {
        ro roVar = ro.a;
        float d = roVar.d(backEvent);
        float e = roVar.e(backEvent);
        float b = roVar.b(backEvent);
        int c = roVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
