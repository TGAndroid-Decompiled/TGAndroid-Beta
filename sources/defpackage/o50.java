package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class o50 extends c4 {
    public static final Parcelable.Creator<o50> CREATOR = new haf((byte) 2);
    public final ny a;
    public final Boolean b;
    public final ugc c;
    public final hi9 d;

    public o50(String str, Boolean bool, String str2, String str3) {
        ny a;
        ugc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = ny.a(str);
            } catch (gi9 | mmd | my e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = ugc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? hi9.a(str3) : null;
    }

    public final hi9 b() {
        hi9 hi9Var = this.d;
        if (hi9Var == null) {
            hi9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return hi9.RESIDENT_KEY_REQUIRED;
            }
        }
        return hi9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o50)) {
            return false;
        }
        o50 o50Var = (o50) obj;
        if (!o0f.a(this.a, o50Var.a) || !o0f.a(this.b, o50Var.b) || !o0f.a(this.c, o50Var.c) || !o0f.a(b(), o50Var.b())) {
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
        StringBuilder p = vo8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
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
        int r = u3f.r(parcel, 20293);
        String str3 = null;
        ny nyVar = this.a;
        if (nyVar == null) {
            str = null;
        } else {
            str = nyVar.a;
        }
        u3f.l(parcel, 2, str);
        u3f.a(parcel, 3, this.b);
        ugc ugcVar = this.c;
        if (ugcVar == null) {
            str2 = null;
        } else {
            str2 = ugcVar.a;
        }
        u3f.l(parcel, 4, str2);
        hi9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        u3f.l(parcel, 5, str3);
        u3f.s(parcel, r);
    }
}
