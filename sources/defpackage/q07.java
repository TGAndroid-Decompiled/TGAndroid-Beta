package defpackage;

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
public final class q07 {
    public static final q07 d = new q07(new cl2((byte) 26, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = lbf.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public q07(cl2 cl2Var) {
        this.a = (Uri) cl2Var.b;
        this.b = (String) cl2Var.c;
        this.c = (Bundle) cl2Var.d;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q07)) {
            return false;
        }
        q07 q07Var = (q07) obj;
        if (Objects.equals(this.a, q07Var.a) && Objects.equals(this.b, q07Var.b)) {
            if (this.c == null) {
                z = true;
            } else {
                z = false;
            }
            if (q07Var.c == null) {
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
