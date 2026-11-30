package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e50 extends c4 {
    public static final Parcelable.Creator<e50> CREATOR = new i9f((byte) 2);
    public final ay a;
    public final Boolean b;
    public final sfc c;
    public final gh9 d;

    public e50(String str, Boolean bool, String str2, String str3) {
        ay a;
        sfc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = ay.a(str);
            } catch (fh9 | mld | zx e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = sfc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? gh9.a(str3) : null;
    }

    public final gh9 b() {
        gh9 gh9Var = this.d;
        if (gh9Var == null) {
            gh9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return gh9.RESIDENT_KEY_REQUIRED;
            }
        }
        return gh9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e50)) {
            return false;
        }
        e50 e50Var = (e50) obj;
        if (!nze.a(this.a, e50Var.a) || !nze.a(this.b, e50Var.b) || !nze.a(this.c, e50Var.c) || !nze.a(b(), e50Var.b())) {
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
        StringBuilder p = tn8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return b00.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = u2f.r(parcel, 20293);
        String str3 = null;
        ay ayVar = this.a;
        if (ayVar == null) {
            str = null;
        } else {
            str = ayVar.a;
        }
        u2f.l(parcel, 2, str);
        u2f.a(parcel, 3, this.b);
        sfc sfcVar = this.c;
        if (sfcVar == null) {
            str2 = null;
        } else {
            str2 = sfcVar.a;
        }
        u2f.l(parcel, 4, str2);
        gh9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        u2f.l(parcel, 5, str3);
        u2f.s(parcel, r);
    }
}
