package defpackage;

import android.view.Surface;
public final class iqb {
    public final Surface a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public iqb(Surface surface, int i, int i2, int i3, boolean z) {
        boolean z2;
        if (i3 != 0 && i3 != 90 && i3 != 180 && i3 != 270) {
            z2 = false;
        } else {
            z2 = true;
        }
        wyh.e("orientationDegrees must be 0, 90, 180, or 270", z2);
        this.a = surface;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof iqb) {
                iqb iqbVar = (iqb) obj;
                if (this.b == iqbVar.b && this.c == iqbVar.c && this.d == iqbVar.d && this.e == iqbVar.e && this.a.equals(iqbVar.a)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + (this.e ? 1 : 0);
    }
}
