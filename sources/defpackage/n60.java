package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new iff((byte) 2);
    public final lz a;
    public final Boolean b;
    public final tlc c;
    public final gm9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        tlc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (fm9 | kz | ord e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = tlc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? gm9.a(str3) : null;
    }

    public final gm9 b() {
        gm9 gm9Var = this.d;
        if (gm9Var == null) {
            gm9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return gm9.RESIDENT_KEY_REQUIRED;
            }
        }
        return gm9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        if (!x5f.a(this.a, n60Var.a) || !x5f.a(this.b, n60Var.b) || !x5f.a(this.c, n60Var.c) || !x5f.a(b(), n60Var.b())) {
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
        StringBuilder p = zs8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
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
        int r = c9f.r(parcel, 20293);
        String str3 = null;
        lz lzVar = this.a;
        if (lzVar == null) {
            str = null;
        } else {
            str = lzVar.a;
        }
        c9f.l(parcel, 2, str);
        c9f.a(parcel, 3, this.b);
        tlc tlcVar = this.c;
        if (tlcVar == null) {
            str2 = null;
        } else {
            str2 = tlcVar.a;
        }
        c9f.l(parcel, 4, str2);
        gm9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        c9f.l(parcel, 5, str3);
        c9f.s(parcel, r);
    }
}
