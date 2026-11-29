package defpackage;

import java.util.Arrays;
public final class hne extends sne {
    public final String a;

    public hne(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        sne sneVar = (sne) obj;
        int zza = sneVar.zza();
        int c = sne.c((byte) 96);
        if (c != zza) {
            return c - sneVar.zza();
        }
        String str = ((hne) sneVar).a;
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
        if (obj == null || hne.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((hne) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(sne.c((byte) 96)), this.a});
    }

    public final String toString() {
        return b10.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return sne.c((byte) 96);
    }
}
