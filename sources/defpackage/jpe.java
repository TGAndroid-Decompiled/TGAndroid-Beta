package defpackage;

import java.util.Arrays;
public final class jpe extends zqe {
    public final boolean a;

    public jpe(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        zqe zqeVar = (zqe) obj;
        int zza = zqeVar.zza();
        int c = zqe.c((byte) -32);
        if (c != zza) {
            return c - zqeVar.zza();
        }
        jpe jpeVar = (jpe) zqeVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != jpeVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jpe.class == obj.getClass() && this.a == ((jpe) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zqe.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return zqe.c((byte) -32);
    }
}
