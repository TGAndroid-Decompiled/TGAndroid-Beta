package defpackage;

import android.view.Surface;
public final class f0c {
    public final Surface a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public f0c(Surface surface, int i, int i2, int i3, boolean z) {
        boolean z2;
        if (i3 != 0 && i3 != 90 && i3 != 180 && i3 != 270) {
            z2 = false;
        } else {
            z2 = true;
        }
        alf.e("orientationDegrees must be 0, 90, 180, or 270", z2);
        this.a = surface;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof f0c) {
                f0c f0cVar = (f0c) obj;
                if (this.b == f0cVar.b && this.c == f0cVar.c && this.d == f0cVar.d && this.e == f0cVar.e && this.a.equals(f0cVar.a)) {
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
