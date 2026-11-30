package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e50 extends c4 {
    public static final Parcelable.Creator<e50> CREATOR = new q7f((byte) 2);
    public final ay a;
    public final Boolean b;
    public final lec c;
    public final zf9 d;

    public e50(String str, Boolean bool, String str2, String str3) {
        ay a;
        lec a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = ay.a(str);
            } catch (ujd | yf9 | zx e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = lec.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? zf9.a(str3) : null;
    }

    public final zf9 b() {
        zf9 zf9Var = this.d;
        if (zf9Var == null) {
            zf9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return zf9.RESIDENT_KEY_REQUIRED;
            }
        }
        return zf9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e50)) {
            return false;
        }
        e50 e50Var = (e50) obj;
        if (!txe.a(this.a, e50Var.a) || !txe.a(this.b, e50Var.b) || !txe.a(this.c, e50Var.c) || !txe.a(b(), e50Var.b())) {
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
        StringBuilder p = km8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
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
        int r = a1f.r(parcel, 20293);
        String str3 = null;
        ay ayVar = this.a;
        if (ayVar == null) {
            str = null;
        } else {
            str = ayVar.a;
        }
        a1f.l(parcel, 2, str);
        a1f.a(parcel, 3, this.b);
        lec lecVar = this.c;
        if (lecVar == null) {
            str2 = null;
        } else {
            str2 = lecVar.a;
        }
        a1f.l(parcel, 4, str2);
        zf9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        a1f.l(parcel, 5, str3);
        a1f.s(parcel, r);
    }
}
