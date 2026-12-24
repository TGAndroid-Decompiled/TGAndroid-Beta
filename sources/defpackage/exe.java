package defpackage;

import java.util.Arrays;
public final class exe extends uye {
    public final boolean a;

    public exe(boolean z) {
        this.a = z;
    }

    @Override
    public final int compareTo(Object obj) {
        int i;
        uye uyeVar = (uye) obj;
        int zza = uyeVar.zza();
        int c = uye.c((byte) -32);
        if (c != zza) {
            return c - uyeVar.zza();
        }
        exe exeVar = (exe) uyeVar;
        int i2 = 21;
        if (true != this.a) {
            i = 20;
        } else {
            i = 21;
        }
        if (true != exeVar.a) {
            i2 = 20;
        }
        return i - i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && exe.class == obj.getClass() && this.a == ((exe) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(uye.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override
    public final int zza() {
        return uye.c((byte) -32);
    }
}
