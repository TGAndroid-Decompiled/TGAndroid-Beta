package defpackage;

import java.util.Arrays;
public final class pre extends fte {
    public final boolean a;

    public pre(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        fte fteVar = (fte) obj;
        int zza = fteVar.zza();
        int c = fte.c((byte) -32);
        if (c != zza) {
            return c - fteVar.zza();
        }
        pre preVar = (pre) fteVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != preVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pre.class == obj.getClass() && this.a == ((pre) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(fte.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return fte.c((byte) -32);
    }
}
