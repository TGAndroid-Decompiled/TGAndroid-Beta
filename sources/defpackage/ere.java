package defpackage;

import java.util.Arrays;
public final class ere extends use {
    public final boolean a;

    public ere(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        use useVar = (use) obj;
        int zza = useVar.zza();
        int c = use.c((byte) -32);
        if (c != zza) {
            return c - useVar.zza();
        }
        ere ereVar = (ere) useVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != ereVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ere.class == obj.getClass() && this.a == ((ere) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(use.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return use.c((byte) -32);
    }
}
