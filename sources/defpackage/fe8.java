package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class fe8 extends qa9 {
    public static final String c;
    public final float b;

    static {
        String str = nkc.a;
        c = "1";
    }

    public fe8(float f) {
        boolean z;
        if (f >= 0.0f && f <= 100.0f) {
            z = true;
        } else {
            z = false;
        }
        g5f.e("percent must be in the range of [0, 100]", z);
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
        bundle.putInt(qa9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fe8)) {
            return false;
        }
        if (this.b != ((fe8) obj).b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public fe8() {
        this.b = -1.0f;
    }
}
