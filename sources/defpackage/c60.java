package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c60 extends c4 {
    public static final Parcelable.Creator<c60> CREATOR = new kbf((byte) 2);
    public final bz a;
    public final Boolean b;
    public final vhc c;
    public final aj9 d;

    public c60(String str, Boolean bool, String str2, String str3) {
        bz a;
        vhc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = bz.a(str);
            } catch (az | pnd | zi9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = vhc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? aj9.a(str3) : null;
    }

    public final aj9 b() {
        aj9 aj9Var = this.d;
        if (aj9Var == null) {
            aj9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return aj9.RESIDENT_KEY_REQUIRED;
            }
        }
        return aj9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c60)) {
            return false;
        }
        c60 c60Var = (c60) obj;
        if (!p1f.a(this.a, c60Var.a) || !p1f.a(this.b, c60Var.b) || !p1f.a(this.c, c60Var.c) || !p1f.a(b(), c60Var.b())) {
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
        StringBuilder p = op8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return a10.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = v4f.r(parcel, 20293);
        String str3 = null;
        bz bzVar = this.a;
        if (bzVar == null) {
            str = null;
        } else {
            str = bzVar.a;
        }
        v4f.l(parcel, 2, str);
        v4f.a(parcel, 3, this.b);
        vhc vhcVar = this.c;
        if (vhcVar == null) {
            str2 = null;
        } else {
            str2 = vhcVar.a;
        }
        v4f.l(parcel, 4, str2);
        aj9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        v4f.l(parcel, 5, str3);
        v4f.s(parcel, r);
    }
}
