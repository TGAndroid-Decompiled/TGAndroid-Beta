package defpackage;

import java.util.Arrays;
public final class qsh extends bth {
    public final String a;

    public qsh(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        bth bthVar = (bth) obj;
        int zza = bthVar.zza();
        int c = bth.c((byte) 96);
        if (c != zza) {
            return c - bthVar.zza();
        }
        String str = ((qsh) bthVar).a;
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
        if (obj == null || qsh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((qsh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bth.c((byte) 96)), this.a});
    }

    public final String toString() {
        return c50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return bth.c((byte) 96);
    }
}
