package defpackage;

import java.util.Arrays;
public final class q6f extends g8f {
    public final boolean a;

    public q6f(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        g8f g8fVar = (g8f) obj;
        int zza = g8fVar.zza();
        int c = g8f.c((byte) -32);
        if (c != zza) {
            return c - g8fVar.zza();
        }
        q6f q6fVar = (q6f) g8fVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != q6fVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q6f.class == obj.getClass() && this.a == ((q6f) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(g8f.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return g8f.c((byte) -32);
    }
}
