package defpackage;

import java.util.Arrays;
public final class cme extends sne {
    public final boolean a;

    public cme(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        sne sneVar = (sne) obj;
        int zza = sneVar.zza();
        int c = sne.c((byte) -32);
        if (c != zza) {
            return c - sneVar.zza();
        }
        cme cmeVar = (cme) sneVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != cmeVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cme.class == obj.getClass() && this.a == ((cme) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(sne.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return sne.c((byte) -32);
    }
}
