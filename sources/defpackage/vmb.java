package defpackage;

import android.os.SystemClock;
public final class vmb {
    public final short a;
    public float b;
    public float c;
    public long d;

    public vmb(long j) {
        this.a = (int) j;
    }

    public final float a() {
        if (this.d == 0) {
            return this.c;
        }
        float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.d)) / this.a;
        if (uptimeMillis >= 1.0f) {
            this.d = 0L;
            return this.c;
        }
        float f = this.b;
        return (i63.h.getInterpolation(uptimeMillis) * (this.c - f)) + f;
    }

    public final boolean b() {
        if (this.d != 0 && SystemClock.uptimeMillis() < this.d + this.a) {
            return true;
        }
        return false;
    }

    public final void c(boolean z, float f) {
        if (f == this.c && (z || this.d == 0)) {
            return;
        }
        if (z && Math.abs(f - a()) > 0.001f) {
            this.b = a();
            this.d = SystemClock.uptimeMillis();
        } else {
            this.d = 0L;
        }
        this.c = f;
    }

    public vmb() {
        this(320L);
    }
}
