package defpackage;

import java.util.Arrays;
public final class qle extends gne {
    public final boolean a;

    public qle(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        gne gneVar = (gne) obj;
        int zza = gneVar.zza();
        int c = gne.c((byte) -32);
        if (c != zza) {
            return c - gneVar.zza();
        }
        qle qleVar = (qle) gneVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != qleVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qle.class == obj.getClass() && this.a == ((qle) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(gne.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return gne.c((byte) -32);
    }
}
