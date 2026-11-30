package defpackage;

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
public final class hv6 {
    public static final hv6 d = new hv6(new cn3((byte) 17, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = egc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public hv6(cn3 cn3Var) {
        this.a = (Uri) cn3Var.b;
        this.b = (String) cn3Var.c;
        this.c = (Bundle) cn3Var.d;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hv6)) {
            return false;
        }
        hv6 hv6Var = (hv6) obj;
        if (Objects.equals(this.a, hv6Var.a) && Objects.equals(this.b, hv6Var.b)) {
            if (this.c == null) {
                z = true;
            } else {
                z = false;
            }
            if (hv6Var.c == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i = 0;
        Uri uri = this.a;
        if (uri == null) {
            hashCode = 0;
        } else {
            hashCode = uri.hashCode();
        }
        int i2 = hashCode * 31;
        String str = this.b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        if (this.c != null) {
            i = 1;
        }
        return i3 + i;
    }
}
