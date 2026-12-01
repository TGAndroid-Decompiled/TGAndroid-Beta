package defpackage;

import java.util.Arrays;
public final class koe extends aqe {
    public final boolean a;

    public koe(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        aqe aqeVar = (aqe) obj;
        int zza = aqeVar.zza();
        int c = aqe.c((byte) -32);
        if (c != zza) {
            return c - aqeVar.zza();
        }
        koe koeVar = (koe) aqeVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != koeVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && koe.class == obj.getClass() && this.a == ((koe) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(aqe.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return aqe.c((byte) -32);
    }
}
