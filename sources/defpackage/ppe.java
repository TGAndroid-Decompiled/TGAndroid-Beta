package defpackage;

import java.util.Arrays;
public final class ppe extends aqe {
    public final String a;

    public ppe(String str) {
        this.a = str;
    }

    @Override
    public final int compareTo(Object obj) {
        aqe aqeVar = (aqe) obj;
        int zza = aqeVar.zza();
        int c = aqe.c((byte) 96);
        if (c != zza) {
            return c - aqeVar.zza();
        }
        String str = ((ppe) aqeVar).a;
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
        if (obj == null || ppe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ppe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(aqe.c((byte) 96)), this.a});
    }

    public final String toString() {
        return m00.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override
    public final int zza() {
        return aqe.c((byte) 96);
    }
}
