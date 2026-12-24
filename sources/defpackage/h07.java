package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class h07 {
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
    public final pv5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final lv5 g;
    public final byte[] h;

    static {
        String str = spc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public h07(g07 g07Var) {
        boolean z;
        byte[] bArr;
        if (g07Var.f && g07Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        uaf.p(z);
        UUID uuid = g07Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = g07Var.b;
        this.c = g07Var.c;
        this.d = g07Var.d;
        this.f = g07Var.f;
        this.e = g07Var.e;
        this.g = g07Var.g;
        byte[] bArr2 = g07Var.h;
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
        if (!(obj instanceof h07)) {
            return false;
        }
        h07 h07Var = (h07) obj;
        if (this.a.equals(h07Var.a) && Objects.equals(this.b, h07Var.b) && Objects.equals(this.c, h07Var.c) && this.d == h07Var.d && this.f == h07Var.f && this.e == h07Var.e && this.g.equals(h07Var.g) && Arrays.equals(this.h, h07Var.h)) {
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
