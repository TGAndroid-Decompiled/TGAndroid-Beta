package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new sff((byte) 2);
    public final lz a;
    public final Boolean b;
    public final amc c;
    public final jm9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        amc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (im9 | kz | yrd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = amc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? jm9.a(str3) : null;
    }

    public final jm9 b() {
        jm9 jm9Var = this.d;
        if (jm9Var == null) {
            jm9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return jm9.RESIDENT_KEY_REQUIRED;
            }
        }
        return jm9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        if (!h6f.a(this.a, n60Var.a) || !h6f.a(this.b, n60Var.b) || !h6f.a(this.c, n60Var.c) || !h6f.a(b(), n60Var.b())) {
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
        StringBuilder p = ct8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return o40.l(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = m9f.r(parcel, 20293);
        String str3 = null;
        lz lzVar = this.a;
        if (lzVar == null) {
            str = null;
        } else {
            str = lzVar.a;
        }
        m9f.l(parcel, 2, str);
        m9f.a(parcel, 3, this.b);
        amc amcVar = this.c;
        if (amcVar == null) {
            str2 = null;
        } else {
            str2 = amcVar.a;
        }
        m9f.l(parcel, 4, str2);
        jm9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        m9f.l(parcel, 5, str3);
        m9f.s(parcel, r);
    }
}
