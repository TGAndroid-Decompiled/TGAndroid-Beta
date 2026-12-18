package defpackage;

import java.util.Arrays;
public final class v4f extends t5f {
    public final long a;

    public v4f(long j) {
        this.a = j;
    }

    @Override
    public final int compareTo(Object obj) {
        t5f t5fVar = (t5f) obj;
        if (zza() != t5fVar.zza()) {
            return zza() - t5fVar.zza();
        }
        int i = (Math.abs(this.a) > Math.abs(((v4f) t5fVar).a) ? 1 : (Math.abs(this.a) == Math.abs(((v4f) t5fVar).a) ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        if (i > 0) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v4f.class == obj.getClass() && this.a == ((v4f) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override
    public final int zza() {
        byte b;
        if (this.a >= 0) {
            b = 0;
        } else {
            b = 32;
        }
        return t5f.c(b);
    }
}
