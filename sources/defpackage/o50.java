package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class o50 extends c4 {
    public static final Parcelable.Creator<o50> CREATOR = new laf((byte) 2);
    public final ny a;
    public final Boolean b;
    public final ahc c;
    public final ki9 d;

    public o50(String str, Boolean bool, String str2, String str3) {
        ny a;
        ahc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = ny.a(str);
            } catch (ji9 | my | qmd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = ahc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? ki9.a(str3) : null;
    }

    public final ki9 b() {
        ki9 ki9Var = this.d;
        if (ki9Var == null) {
            ki9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return ki9.RESIDENT_KEY_REQUIRED;
            }
        }
        return ki9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o50)) {
            return false;
        }
        o50 o50Var = (o50) obj;
        if (!s0f.a(this.a, o50Var.a) || !s0f.a(this.b, o50Var.b) || !s0f.a(this.c, o50Var.c) || !s0f.a(b(), o50Var.b())) {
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
        StringBuilder p = zo8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return m00.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = y3f.r(parcel, 20293);
        String str3 = null;
        ny nyVar = this.a;
        if (nyVar == null) {
            str = null;
        } else {
            str = nyVar.a;
        }
        y3f.l(parcel, 2, str);
        y3f.a(parcel, 3, this.b);
        ahc ahcVar = this.c;
        if (ahcVar == null) {
            str2 = null;
        } else {
            str2 = ahcVar.a;
        }
        y3f.l(parcel, 4, str2);
        ki9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        y3f.l(parcel, 5, str3);
        y3f.s(parcel, r);
    }
}
