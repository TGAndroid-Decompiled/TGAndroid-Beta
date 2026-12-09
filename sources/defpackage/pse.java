package defpackage;

import java.util.Arrays;
public final class pse extends nte {
    public final long a;

    public pse(long j) {
        this.a = j;
    }

    @Override
    public final int compareTo(Object obj) {
        nte nteVar = (nte) obj;
        if (zza() != nteVar.zza()) {
            return zza() - nteVar.zza();
        }
        int i = (Math.abs(this.a) > Math.abs(((pse) nteVar).a) ? 1 : (Math.abs(this.a) == Math.abs(((pse) nteVar).a) ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        if (i > 0) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pse.class == obj.getClass() && this.a == ((pse) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override
    public final int zza() {
        byte b;
        if (this.a >= 0) {
            b = 0;
        } else {
            b = 32;
        }
        return nte.c(b);
    }
}
