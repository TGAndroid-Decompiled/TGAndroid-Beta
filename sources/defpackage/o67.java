package defpackage;

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
public final class o67 {
    public static final o67 d = new o67(new b73((byte) 22, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = ayc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public o67(b73 b73Var) {
        this.a = (Uri) b73Var.b;
        this.b = (String) b73Var.c;
        this.c = (Bundle) b73Var.d;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o67)) {
            return false;
        }
        o67 o67Var = (o67) obj;
        if (Objects.equals(this.a, o67Var.a) && Objects.equals(this.b, o67Var.b)) {
            if (this.c == null) {
                z = true;
            } else {
                z = false;
            }
            if (o67Var.c == null) {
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
