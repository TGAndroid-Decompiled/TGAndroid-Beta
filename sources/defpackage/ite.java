package defpackage;

import java.util.Arrays;
public final class ite extends yue {
    public final boolean a;

    public ite(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        yue yueVar = (yue) obj;
        int zza = yueVar.zza();
        int c = yue.c((byte) -32);
        if (c != zza) {
            return c - yueVar.zza();
        }
        ite iteVar = (ite) yueVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != iteVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ite.class == obj.getClass() && this.a == ((ite) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yue.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return yue.c((byte) -32);
    }
}
