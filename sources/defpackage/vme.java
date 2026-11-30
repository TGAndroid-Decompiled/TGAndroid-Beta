package defpackage;

import java.util.Arrays;
public final class vme extends gne {
    public final String a;

    public vme(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        gne gneVar = (gne) obj;
        int zza = gneVar.zza();
        int c = gne.c((byte) 96);
        if (c != zza) {
            return c - gneVar.zza();
        }
        String str = ((vme) gneVar).a;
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
        if (obj == null || vme.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((vme) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(gne.c((byte) 96)), this.a});
    }

    public final String toString() {
        return b00.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return gne.c((byte) 96);
    }
}
