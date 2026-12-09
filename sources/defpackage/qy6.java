package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class qy6 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final UUID a;
    public final Uri b;
    public final gu5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final cu5 g;
    public final byte[] h;

    static {
        String str = wkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public qy6(py6 py6Var) {
        boolean z;
        byte[] bArr;
        if (py6Var.f && py6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        p5f.p(z);
        UUID uuid = py6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = py6Var.b;
        this.c = py6Var.c;
        this.d = py6Var.d;
        this.f = py6Var.f;
        this.e = py6Var.e;
        this.g = py6Var.g;
        byte[] bArr2 = py6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        } else {
            bArr = null;
        }
        this.h = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qy6)) {
            return false;
        }
        qy6 qy6Var = (qy6) obj;
        if (this.a.equals(qy6Var.a) && Objects.equals(this.b, qy6Var.b) && Objects.equals(this.c, qy6Var.c) && this.d == qy6Var.d && this.f == qy6Var.f && this.e == qy6Var.e && this.g.equals(qy6Var.g) && Arrays.equals(this.h, qy6Var.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        if (uri != null) {
            i2 = uri.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.g.hashCode();
        return Arrays.hashCode(this.h) + ((hashCode3 + ((((((((hashCode2 + ((hashCode + i2) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
