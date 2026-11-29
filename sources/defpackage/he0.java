package defpackage;

import android.window.BackEvent;
public final class he0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public he0(BackEvent backEvent) {
        zo zoVar = zo.a;
        float d = zoVar.d(backEvent);
        float e = zoVar.e(backEvent);
        float b = zoVar.b(backEvent);
        int c = zoVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
