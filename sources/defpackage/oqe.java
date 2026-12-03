package defpackage;

import java.util.Arrays;
public final class oqe extends zqe {
    public final String a;

    public oqe(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        zqe zqeVar = (zqe) obj;
        int zza = zqeVar.zza();
        int c = zqe.c((byte) 96);
        if (c != zza) {
            return c - zqeVar.zza();
        }
        String str = ((oqe) zqeVar).a;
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
        if (obj == null || oqe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((oqe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zqe.c((byte) 96)), this.a});
    }

    public final String toString() {
        return a10.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return zqe.c((byte) 96);
    }
}
