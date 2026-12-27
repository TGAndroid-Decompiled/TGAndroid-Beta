package defpackage;

import java.util.Arrays;
public final class brg extends mrg {
    public final String a;

    public brg(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        mrg mrgVar = (mrg) obj;
        int zza = mrgVar.zza();
        int c = mrg.c((byte) 96);
        if (c != zza) {
            return c - mrgVar.zza();
        }
        String str = ((brg) mrgVar).a;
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
        if (obj == null || brg.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((brg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mrg.c((byte) 96)), this.a});
    }

    public final String toString() {
        return w50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return mrg.c((byte) 96);
    }
}
