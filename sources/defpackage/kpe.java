package defpackage;

import java.util.Arrays;
public final class kpe extends are {
    public final boolean a;

    public kpe(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        are areVar = (are) obj;
        int zza = areVar.zza();
        int c = are.c((byte) -32);
        if (c != zza) {
            return c - areVar.zza();
        }
        kpe kpeVar = (kpe) areVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != kpeVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kpe.class == obj.getClass() && this.a == ((kpe) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(are.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return are.c((byte) -32);
    }
}
