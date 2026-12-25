package defpackage;

import java.util.Arrays;
public final class h5f extends x6f {
    public final boolean a;

    public h5f(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        x6f x6fVar = (x6f) obj;
        int zza = x6fVar.zza();
        int c = x6f.c((byte) -32);
        if (c != zza) {
            return c - x6fVar.zza();
        }
        h5f h5fVar = (h5f) x6fVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != h5fVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h5f.class == obj.getClass() && this.a == ((h5f) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(x6f.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return x6f.c((byte) -32);
    }
}
