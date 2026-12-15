package defpackage;

import java.util.Arrays;
public final class bve extends mve {
    public final String a;

    public bve(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        mve mveVar = (mve) obj;
        int zza = mveVar.zza();
        int c = mve.c((byte) 96);
        if (c != zza) {
            return c - mveVar.zza();
        }
        String str = ((bve) mveVar).a;
        int length = str.length();
        String str2 = this.a;
        if (str2.length() != length) {
            return str2.length() - str.length();
        }
        return str2.compareTo(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bve.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((bve) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mve.c((byte) 96)), this.a});
    }

    public final String toString() {
        return o40.l(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return mve.c((byte) 96);
    }
}
