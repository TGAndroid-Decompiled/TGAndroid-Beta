package defpackage;

import java.util.Arrays;
public final class dgh extends thh {
    public final boolean a;

    public dgh(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        thh thhVar = (thh) obj;
        int zza = thhVar.zza();
        int c = thh.c((byte) -32);
        if (c != zza) {
            return c - thhVar.zza();
        }
        dgh dghVar = (dgh) thhVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != dghVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dgh.class == obj.getClass() && this.a == ((dgh) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(thh.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return thh.c((byte) -32);
    }
}
