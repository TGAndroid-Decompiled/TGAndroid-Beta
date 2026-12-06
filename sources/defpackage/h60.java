package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class h60 extends c4 {
    public static final Parcelable.Creator<h60> CREATOR = new fdf((byte) 2);
    public final gz a;
    public final Boolean b;
    public final rjc c;
    public final rk9 d;

    public h60(String str, Boolean bool, String str2, String str3) {
        gz a;
        rjc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = gz.a(str);
            } catch (fz | kpd | qk9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = rjc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? rk9.a(str3) : null;
    }

    public final rk9 b() {
        rk9 rk9Var = this.d;
        if (rk9Var == null) {
            rk9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return rk9.RESIDENT_KEY_REQUIRED;
            }
        }
        return rk9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h60)) {
            return false;
        }
        h60 h60Var = (h60) obj;
        if (!o3f.a(this.a, h60Var.a) || !o3f.a(this.b, h60Var.b) || !o3f.a(this.c, h60Var.c) || !o3f.a(b(), h60Var.b())) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = er8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return f10.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = u6f.r(parcel, 20293);
        String str3 = null;
        gz gzVar = this.a;
        if (gzVar == null) {
            str = null;
        } else {
            str = gzVar.a;
        }
        u6f.l(parcel, 2, str);
        u6f.a(parcel, 3, this.b);
        rjc rjcVar = this.c;
        if (rjcVar == null) {
            str2 = null;
        } else {
            str2 = rjcVar.a;
        }
        u6f.l(parcel, 4, str2);
        rk9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        u6f.l(parcel, 5, str3);
        u6f.s(parcel, r);
    }
}
