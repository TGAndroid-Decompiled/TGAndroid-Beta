package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m60 extends c4 {
    public static final Parcelable.Creator<m60> CREATOR = new qdf((byte) 2);
    public final kz a;
    public final Boolean b;
    public final akc c;
    public final dl9 d;

    public m60(String str, Boolean bool, String str2, String str3) {
        kz a;
        akc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = kz.a(str);
            } catch (cl9 | jz | wpd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = akc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? dl9.a(str3) : null;
    }

    public final dl9 b() {
        dl9 dl9Var = this.d;
        if (dl9Var == null) {
            dl9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return dl9.RESIDENT_KEY_REQUIRED;
            }
        }
        return dl9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m60)) {
            return false;
        }
        m60 m60Var = (m60) obj;
        if (!d4f.a(this.a, m60Var.a) || !d4f.a(this.b, m60Var.b) || !d4f.a(this.c, m60Var.c) || !d4f.a(b(), m60Var.b())) {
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
        StringBuilder p = zr8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return j10.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = i7f.r(parcel, 20293);
        String str3 = null;
        kz kzVar = this.a;
        if (kzVar == null) {
            str = null;
        } else {
            str = kzVar.a;
        }
        i7f.l(parcel, 2, str);
        i7f.a(parcel, 3, this.b);
        akc akcVar = this.c;
        if (akcVar == null) {
            str2 = null;
        } else {
            str2 = akcVar.a;
        }
        i7f.l(parcel, 4, str2);
        dl9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        i7f.l(parcel, 5, str3);
        i7f.s(parcel, r);
    }
}
