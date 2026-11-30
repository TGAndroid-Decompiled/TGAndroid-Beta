package defpackage;

import java.util.Arrays;
public final class noe extends yoe {
    public final String a;

    public noe(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        yoe yoeVar = (yoe) obj;
        int zza = yoeVar.zza();
        int c = yoe.c((byte) 96);
        if (c != zza) {
            return c - yoeVar.zza();
        }
        String str = ((noe) yoeVar).a;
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
        if (obj == null || noe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((noe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yoe.c((byte) 96)), this.a});
    }

    public final String toString() {
        return b00.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return yoe.c((byte) 96);
    }
}
