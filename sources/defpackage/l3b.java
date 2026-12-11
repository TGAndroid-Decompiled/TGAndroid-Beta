package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class l3b extends qa9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = nkc.a;
        d = "1";
        e = "2";
    }

    public l3b(int i, float f) {
        boolean z;
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.e("maxStars must be a positive integer", z);
        if (f >= 0.0f && f <= i) {
            z2 = true;
        }
        g5f.e("starRating is out of range [0, maxStars]", z2);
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
        bundle.putInt(qa9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l3b)) {
            return false;
        }
        l3b l3bVar = (l3b) obj;
        if (this.b != l3bVar.b || this.c != l3bVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public l3b(int i) {
        g5f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
