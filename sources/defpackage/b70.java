package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b70 extends e4 {
    public static final Parcelable.Creator<b70> CREATOR = new kdi((byte) 2);
    public final xz a;
    public final Boolean b;
    public final sif c;
    public final wh9 d;

    public b70(String str, Boolean bool, String str2, String str3) {
        xz a;
        sif a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = xz.a(str);
            } catch (vh9 | wpg | wz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = sif.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? wh9.a(str3) : null;
    }

    public final wh9 b() {
        wh9 wh9Var = this.d;
        if (wh9Var == null) {
            wh9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return wh9.RESIDENT_KEY_REQUIRED;
            }
        }
        return wh9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b70)) {
            return false;
        }
        b70 b70Var = (b70) obj;
        if (!t5i.a(this.a, b70Var.a) || !t5i.a(this.b, b70Var.b) || !t5i.a(this.c, b70Var.c) || !t5i.a(b(), b70Var.b())) {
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
        StringBuilder p = qp8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return c50.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = o8i.r(parcel, 20293);
        String str3 = null;
        xz xzVar = this.a;
        if (xzVar == null) {
            str = null;
        } else {
            str = xzVar.a;
        }
        o8i.l(parcel, 2, str);
        o8i.a(parcel, 3, this.b);
        sif sifVar = this.c;
        if (sifVar == null) {
            str2 = null;
        } else {
            str2 = sifVar.a;
        }
        o8i.l(parcel, 4, str2);
        wh9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        o8i.l(parcel, 5, str3);
        o8i.s(parcel, r);
    }
}
