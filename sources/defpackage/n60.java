package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new uff((byte) 2);
    public final lz a;
    public final Boolean b;
    public final cmc c;
    public final km9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        cmc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (asd | jm9 | kz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = cmc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? km9.a(str3) : null;
    }

    public final km9 b() {
        km9 km9Var = this.d;
        if (km9Var == null) {
            km9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return km9.RESIDENT_KEY_REQUIRED;
            }
        }
        return km9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        if (!j6f.a(this.a, n60Var.a) || !j6f.a(this.b, n60Var.b) || !j6f.a(this.c, n60Var.c) || !j6f.a(b(), n60Var.b())) {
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
        StringBuilder p = dt8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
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
        int r = o9f.r(parcel, 20293);
        String str3 = null;
        lz lzVar = this.a;
        if (lzVar == null) {
            str = null;
        } else {
            str = lzVar.a;
        }
        o9f.l(parcel, 2, str);
        o9f.a(parcel, 3, this.b);
        cmc cmcVar = this.c;
        if (cmcVar == null) {
            str2 = null;
        } else {
            str2 = cmcVar.a;
        }
        o9f.l(parcel, 4, str2);
        km9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        o9f.l(parcel, 5, str3);
        o9f.s(parcel, r);
    }
}
