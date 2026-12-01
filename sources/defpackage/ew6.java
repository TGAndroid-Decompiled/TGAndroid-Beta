package defpackage;

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
public final class ew6 {
    public static final ew6 d = new ew6(new un3((byte) 17, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = mhc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public ew6(un3 un3Var) {
        this.a = (Uri) un3Var.b;
        this.b = (String) un3Var.c;
        this.c = (Bundle) un3Var.d;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ew6)) {
            return false;
        }
        ew6 ew6Var = (ew6) obj;
        if (Objects.equals(this.a, ew6Var.a) && Objects.equals(this.b, ew6Var.b)) {
            if (this.c == null) {
                z = true;
            } else {
                z = false;
            }
            if (ew6Var.c == null) {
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
