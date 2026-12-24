package defpackage;

import java.util.Arrays;
public final class kvf {
    public final String a;
    public final String b;
    public final boolean c;

    public kvf(String str, String str2, boolean z) {
        zkf.f(str);
        this.a = str;
        zkf.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kvf)) {
            return false;
        }
        kvf kvfVar = (kvf) obj;
        if (tjf.a(this.a, kvfVar.a) && tjf.a(this.b, kvfVar.b) && tjf.a(null, null) && this.c == kvfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        zkf.h(null);
        throw null;
    }
}
