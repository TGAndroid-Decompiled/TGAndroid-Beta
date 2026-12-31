package defpackage;

import android.window.BackEvent;
public final class af0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public af0(BackEvent backEvent) {
        np npVar = np.a;
        float d = npVar.d(backEvent);
        float e = npVar.e(backEvent);
        float b = npVar.b(backEvent);
        int c = npVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
