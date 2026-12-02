package defpackage;

import java.util.Arrays;
public final class pqe extends are {
    public final String a;

    public pqe(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        are areVar = (are) obj;
        int zza = areVar.zza();
        int c = are.c((byte) 96);
        if (c != zza) {
            return c - areVar.zza();
        }
        String str = ((pqe) areVar).a;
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
        if (obj == null || pqe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((pqe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(are.c((byte) 96)), this.a});
    }

    public final String toString() {
        return z00.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return are.c((byte) 96);
    }
}
