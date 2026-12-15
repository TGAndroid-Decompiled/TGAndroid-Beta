package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class fz6 {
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
    public final fv5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final bv5 g;
    public final byte[] h;

    static {
        String str = smc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public fz6(ez6 ez6Var) {
        boolean z;
        byte[] bArr;
        if (ez6Var.f && ez6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        o7f.p(z);
        UUID uuid = ez6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = ez6Var.b;
        this.c = ez6Var.c;
        this.d = ez6Var.d;
        this.f = ez6Var.f;
        this.e = ez6Var.e;
        this.g = ez6Var.g;
        byte[] bArr2 = ez6Var.h;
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
        if (!(obj instanceof fz6)) {
            return false;
        }
        fz6 fz6Var = (fz6) obj;
        if (this.a.equals(fz6Var.a) && Objects.equals(this.b, fz6Var.b) && Objects.equals(this.c, fz6Var.c) && this.d == fz6Var.d && this.f == fz6Var.f && this.e == fz6Var.e && this.g.equals(fz6Var.g) && Arrays.equals(this.h, fz6Var.h)) {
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
