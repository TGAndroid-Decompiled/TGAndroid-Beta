package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class nf8 extends xb9 {
    public static final String c;
    public final float b;

    static {
        String str = smc.a;
        c = "1";
    }

    public nf8(float f) {
        boolean z;
        if (f >= 0.0f && f <= 100.0f) {
            z = true;
        } else {
            z = false;
        }
        o7f.e("percent must be in the range of [0, 100]", z);
        this.b = f;
    }

    @Override
    public final boolean b() {
        if (this.b != -1.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(xb9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nf8)) {
            return false;
        }
        if (this.b != ((nf8) obj).b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public nf8() {
        this.b = -1.0f;
    }
}
