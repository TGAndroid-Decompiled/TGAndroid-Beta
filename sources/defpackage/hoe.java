package defpackage;

import java.util.Arrays;
public final class hoe extends xpe {
    public final boolean a;

    public hoe(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        xpe xpeVar = (xpe) obj;
        int zza = xpeVar.zza();
        int c = xpe.c((byte) -32);
        if (c != zza) {
            return c - xpeVar.zza();
        }
        hoe hoeVar = (hoe) xpeVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != hoeVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hoe.class == obj.getClass() && this.a == ((hoe) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpe.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return xpe.c((byte) -32);
    }
}
