package defpackage;

import java.util.Arrays;
public final class jse extends use {
    public final String a;

    public jse(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        use useVar = (use) obj;
        int zza = useVar.zza();
        int c = use.c((byte) 96);
        if (c != zza) {
            return c - useVar.zza();
        }
        String str = ((jse) useVar).a;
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
        if (obj == null || jse.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((jse) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(use.c((byte) 96)), this.a});
    }

    public final String toString() {
        return f10.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return use.c((byte) 96);
    }
}
