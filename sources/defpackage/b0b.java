package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class b0b extends f79 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = ghc.a;
        d = "1";
        e = "2";
    }

    public b0b(int i, float f) {
        boolean z;
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        u1f.e("maxStars must be a positive integer", z);
        if (f >= 0.0f && f <= i) {
            z2 = true;
        }
        u1f.e("starRating is out of range [0, maxStars]", z2);
        this.b = i;
        this.c = f;
    }

    @Override
    public final boolean b() {
        if (this.c != -1.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(f79.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b0b)) {
            return false;
        }
        b0b b0bVar = (b0b) obj;
        if (this.b != b0bVar.b || this.c != b0bVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public b0b(int i) {
        u1f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
