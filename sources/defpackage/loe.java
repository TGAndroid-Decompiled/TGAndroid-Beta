package defpackage;

import java.util.Arrays;
public final class loe extends bqe {
    public final boolean a;

    public loe(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        bqe bqeVar = (bqe) obj;
        int zza = bqeVar.zza();
        int c = bqe.c((byte) -32);
        if (c != zza) {
            return c - bqeVar.zza();
        }
        loe loeVar = (loe) bqeVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != loeVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && loe.class == obj.getClass() && this.a == ((loe) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bqe.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return bqe.c((byte) -32);
    }
}
