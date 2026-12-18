package defpackage;

import java.util.Arrays;
public final class i5f extends t5f {
    public final String a;

    public i5f(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        t5f t5fVar = (t5f) obj;
        int zza = t5fVar.zza();
        int c = t5f.c((byte) 96);
        if (c != zza) {
            return c - t5fVar.zza();
        }
        String str = ((i5f) t5fVar).a;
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
        if (obj == null || i5f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((i5f) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(t5f.c((byte) 96)), this.a});
    }

    public final String toString() {
        return y40.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return t5f.c((byte) 96);
    }
}
