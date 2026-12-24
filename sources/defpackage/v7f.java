package defpackage;

import java.util.Arrays;
public final class v7f extends g8f {
    public final String a;

    public v7f(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        g8f g8fVar = (g8f) obj;
        int zza = g8fVar.zza();
        int c = g8f.c((byte) 96);
        if (c != zza) {
            return c - g8fVar.zza();
        }
        String str = ((v7f) g8fVar).a;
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
        if (obj == null || v7f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((v7f) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(g8f.c((byte) 96)), this.a});
    }

    public final String toString() {
        return y50.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return g8f.c((byte) 96);
    }
}
