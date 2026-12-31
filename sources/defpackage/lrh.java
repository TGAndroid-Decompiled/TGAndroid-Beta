package defpackage;

import java.util.Arrays;
public final class lrh extends bth {
    public final boolean a;

    public lrh(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        bth bthVar = (bth) obj;
        int zza = bthVar.zza();
        int c = bth.c((byte) -32);
        if (c != zza) {
            return c - bthVar.zza();
        }
        lrh lrhVar = (lrh) bthVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != lrhVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lrh.class == obj.getClass() && this.a == ((lrh) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bth.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return bth.c((byte) -32);
    }
}
