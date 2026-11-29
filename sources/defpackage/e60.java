package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e60 extends c4 {
    public static final Parcelable.Creator<e60> CREATOR = new c8f((byte) 2);
    public final bz a;
    public final Boolean b;
    public final wec c;
    public final jg9 d;

    public e60(String str, Boolean bool, String str2, String str3) {
        bz a;
        wec a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = bz.a(str);
            } catch (az | gkd | ig9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = wec.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? jg9.a(str3) : null;
    }

    public final jg9 b() {
        jg9 jg9Var = this.d;
        if (jg9Var == null) {
            jg9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return jg9.RESIDENT_KEY_REQUIRED;
            }
        }
        return jg9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e60)) {
            return false;
        }
        e60 e60Var = (e60) obj;
        if (!fye.a(this.a, e60Var.a) || !fye.a(this.b, e60Var.b) || !fye.a(this.c, e60Var.c) || !fye.a(b(), e60Var.b())) {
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
        StringBuilder p = um8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return b10.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = m1f.r(parcel, 20293);
        String str3 = null;
        bz bzVar = this.a;
        if (bzVar == null) {
            str = null;
        } else {
            str = bzVar.a;
        }
        m1f.l(parcel, 2, str);
        m1f.a(parcel, 3, this.b);
        wec wecVar = this.c;
        if (wecVar == null) {
            str2 = null;
        } else {
            str2 = wecVar.a;
        }
        m1f.l(parcel, 4, str2);
        jg9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        m1f.l(parcel, 5, str3);
        m1f.s(parcel, r);
    }
}
