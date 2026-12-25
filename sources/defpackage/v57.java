package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class v57 {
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
    public final b16 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final x06 g;
    public final byte[] h;

    static {
        String str = swc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public v57(u57 u57Var) {
        boolean z;
        byte[] bArr;
        if (u57Var.f && u57Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        tjf.q(z);
        UUID uuid = u57Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = u57Var.b;
        this.c = u57Var.c;
        this.d = u57Var.d;
        this.f = u57Var.f;
        this.e = u57Var.e;
        this.g = u57Var.g;
        byte[] bArr2 = u57Var.h;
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
        if (!(obj instanceof v57)) {
            return false;
        }
        v57 v57Var = (v57) obj;
        if (this.a.equals(v57Var.a) && Objects.equals(this.b, v57Var.b) && Objects.equals(this.c, v57Var.c) && this.d == v57Var.d && this.f == v57Var.f && this.e == v57Var.e && this.g.equals(v57Var.g) && Arrays.equals(this.h, v57Var.h)) {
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
