package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b60 extends c4 {
    public static final Parcelable.Creator<b60> CREATOR = new kbf((byte) 2);
    public final az a;
    public final Boolean b;
    public final uhc c;
    public final zi9 d;

    public b60(String str, Boolean bool, String str2, String str3) {
        az a;
        uhc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = az.a(str);
            } catch (pnd | yi9 | zy e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = uhc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? zi9.a(str3) : null;
    }

    public final zi9 b() {
        zi9 zi9Var = this.d;
        if (zi9Var == null) {
            zi9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return zi9.RESIDENT_KEY_REQUIRED;
            }
        }
        return zi9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b60)) {
            return false;
        }
        b60 b60Var = (b60) obj;
        if (!p1f.a(this.a, b60Var.a) || !p1f.a(this.b, b60Var.b) || !p1f.a(this.c, b60Var.c) || !p1f.a(b(), b60Var.b())) {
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
        StringBuilder p = np8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return z00.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = v4f.r(parcel, 20293);
        String str3 = null;
        az azVar = this.a;
        if (azVar == null) {
            str = null;
        } else {
            str = azVar.a;
        }
        v4f.l(parcel, 2, str);
        v4f.a(parcel, 3, this.b);
        uhc uhcVar = this.c;
        if (uhcVar == null) {
            str2 = null;
        } else {
            str2 = uhcVar.a;
        }
        v4f.l(parcel, 4, str2);
        zi9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        v4f.l(parcel, 5, str3);
        v4f.s(parcel, r);
    }
}
