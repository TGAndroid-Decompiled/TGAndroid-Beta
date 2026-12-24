package defpackage;

import java.util.Arrays;
public final class jye extends uye {
    public final String a;

    public jye(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        uye uyeVar = (uye) obj;
        int zza = uyeVar.zza();
        int c = uye.c((byte) 96);
        if (c != zza) {
            return c - uyeVar.zza();
        }
        String str = ((jye) uyeVar).a;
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
        if (obj == null || jye.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((jye) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(uye.c((byte) 96)), this.a});
    }

    public final String toString() {
        return o40.l(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return uye.c((byte) 96);
    }
}
