package defpackage;

import android.view.Surface;
public final class aob {
    public final Surface a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public aob(Surface surface, int i, int i2, int i3, boolean z) {
        boolean z2;
        if (i3 != 0 && i3 != 90 && i3 != 180 && i3 != 270) {
            z2 = false;
        } else {
            z2 = true;
        }
        evh.e("orientationDegrees must be 0, 90, 180, or 270", z2);
        this.a = surface;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof aob) {
                aob aobVar = (aob) obj;
                if (this.b == aobVar.b && this.c == aobVar.c && this.d == aobVar.d && this.e == aobVar.e && this.a.equals(aobVar.a)) {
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
