package defpackage;

import java.util.Arrays;
public final class ine extends yoe {
    public final boolean a;

    public ine(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        yoe yoeVar = (yoe) obj;
        int zza = yoeVar.zza();
        int c = yoe.c((byte) -32);
        if (c != zza) {
            return c - yoeVar.zza();
        }
        ine ineVar = (ine) yoeVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != ineVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ine.class == obj.getClass() && this.a == ((ine) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yoe.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return yoe.c((byte) -32);
    }
}
