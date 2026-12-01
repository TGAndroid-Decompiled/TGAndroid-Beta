package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class o50 extends c4 {
    public static final Parcelable.Creator<o50> CREATOR = new kaf((byte) 2);
    public final ny a;
    public final Boolean b;
    public final xgc c;
    public final ki9 d;

    public o50(String str, Boolean bool, String str2, String str3) {
        ny a;
        xgc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = ny.a(str);
            } catch (ji9 | my | pmd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = xgc.a(str2);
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
        if (!r0f.a(this.a, o50Var.a) || !r0f.a(this.b, o50Var.b) || !r0f.a(this.c, o50Var.c) || !r0f.a(b(), o50Var.b())) {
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
        StringBuilder p = yo8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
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
        int r = x3f.r(parcel, 20293);
        String str3 = null;
        ny nyVar = this.a;
        if (nyVar == null) {
            str = null;
        } else {
            str = nyVar.a;
        }
        x3f.l(parcel, 2, str);
        x3f.a(parcel, 3, this.b);
        xgc xgcVar = this.c;
        if (xgcVar == null) {
            str2 = null;
        } else {
            str2 = xgcVar.a;
        }
        x3f.l(parcel, 4, str2);
        ki9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        x3f.l(parcel, 5, str3);
        x3f.s(parcel, r);
    }
}
