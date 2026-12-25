package defpackage;

import java.util.Arrays;
public final class m6f extends x6f {
    public final String a;

    public m6f(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        x6f x6fVar = (x6f) obj;
        int zza = x6fVar.zza();
        int c = x6f.c((byte) 96);
        if (c != zza) {
            return c - x6fVar.zza();
        }
        String str = ((m6f) x6fVar).a;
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
        if (obj == null || m6f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((m6f) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(x6f.c((byte) 96)), this.a});
    }

    public final String toString() {
        return y50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return x6f.c((byte) 96);
    }
}
