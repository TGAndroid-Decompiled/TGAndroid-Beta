package defpackage;

import java.util.Arrays;
public final class mpe extends xpe {
    public final String a;

    public mpe(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        xpe xpeVar = (xpe) obj;
        int zza = xpeVar.zza();
        int c = xpe.c((byte) 96);
        if (c != zza) {
            return c - xpeVar.zza();
        }
        String str = ((mpe) xpeVar).a;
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
        if (obj == null || mpe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((mpe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpe.c((byte) 96)), this.a});
    }

    public final String toString() {
        return m00.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return xpe.c((byte) 96);
    }
}
