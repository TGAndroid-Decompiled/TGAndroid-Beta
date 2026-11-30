package defpackage;

import java.util.Arrays;
public final class aoe extends yoe {
    public final long a;

    public aoe(long j) {
        this.a = j;
    }

    @Override
    public final int compareTo(Object obj) {
        yoe yoeVar = (yoe) obj;
        if (zza() != yoeVar.zza()) {
            return zza() - yoeVar.zza();
        }
        int i = (Math.abs(this.a) > Math.abs(((aoe) yoeVar).a) ? 1 : (Math.abs(this.a) == Math.abs(((aoe) yoeVar).a) ? 0 : -1));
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
        if (obj != null && aoe.class == obj.getClass() && this.a == ((aoe) obj).a) {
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
        return yoe.c(b);
    }
}
