package defpackage;

import java.util.Arrays;
public final class ute extends kve {
    public final boolean a;

    public ute(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        kve kveVar = (kve) obj;
        int zza = kveVar.zza();
        int c = kve.c((byte) -32);
        if (c != zza) {
            return c - kveVar.zza();
        }
        ute uteVar = (ute) kveVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != uteVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ute.class == obj.getClass() && this.a == ((ute) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(kve.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return kve.c((byte) -32);
    }
}
