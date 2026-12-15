package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new wff((byte) 2);
    public final lz a;
    public final Boolean b;
    public final fmc c;
    public final mm9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        fmc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (csd | kz | lm9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = fmc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? mm9.a(str3) : null;
    }

    public final mm9 b() {
        mm9 mm9Var = this.d;
        if (mm9Var == null) {
            mm9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return mm9.RESIDENT_KEY_REQUIRED;
            }
        }
        return mm9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        if (!l6f.a(this.a, n60Var.a) || !l6f.a(this.b, n60Var.b) || !l6f.a(this.c, n60Var.c) || !l6f.a(b(), n60Var.b())) {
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
        StringBuilder p = ft8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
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
        int r = q9f.r(parcel, 20293);
        String str3 = null;
        lz lzVar = this.a;
        if (lzVar == null) {
            str = null;
        } else {
            str = lzVar.a;
        }
        q9f.l(parcel, 2, str);
        q9f.a(parcel, 3, this.b);
        fmc fmcVar = this.c;
        if (fmcVar == null) {
            str2 = null;
        } else {
            str2 = fmcVar.a;
        }
        q9f.l(parcel, 4, str2);
        mm9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        q9f.l(parcel, 5, str3);
        q9f.s(parcel, r);
    }
}
