package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g70 extends c4 {
    public static final Parcelable.Creator<g70> CREATOR = new w5i((byte) 2);
    public final b00 a;
    public final Boolean b;
    public final paf c;
    public final jn9 d;

    public g70(String str, Boolean bool, String str2, String str3) {
        b00 a;
        paf a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = b00.a(str);
            } catch (a00 | gig | in9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = paf.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? jn9.a(str3) : null;
    }

    public final jn9 b() {
        jn9 jn9Var = this.d;
        if (jn9Var == null) {
            jn9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return jn9.RESIDENT_KEY_REQUIRED;
            }
        }
        return jn9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g70)) {
            return false;
        }
        g70 g70Var = (g70) obj;
        if (!kxh.a(this.a, g70Var.a) || !kxh.a(this.b, g70Var.b) || !kxh.a(this.c, g70Var.c) || !kxh.a(b(), g70Var.b())) {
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
        StringBuilder p = nu8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return h50.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = n0i.r(parcel, 20293);
        String str3 = null;
        b00 b00Var = this.a;
        if (b00Var == null) {
            str = null;
        } else {
            str = b00Var.a;
        }
        n0i.l(parcel, 2, str);
        n0i.a(parcel, 3, this.b);
        paf pafVar = this.c;
        if (pafVar == null) {
            str2 = null;
        } else {
            str2 = pafVar.a;
        }
        n0i.l(parcel, 4, str2);
        jn9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        n0i.l(parcel, 5, str3);
        n0i.s(parcel, r);
    }
}
