package defpackage;

import java.util.Arrays;
public final class ste extends ive {
    public final boolean a;

    public ste(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        ive iveVar = (ive) obj;
        int zza = iveVar.zza();
        int c = ive.c((byte) -32);
        if (c != zza) {
            return c - iveVar.zza();
        }
        ste steVar = (ste) iveVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != steVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ste.class == obj.getClass() && this.a == ((ste) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ive.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return ive.c((byte) -32);
    }
}
