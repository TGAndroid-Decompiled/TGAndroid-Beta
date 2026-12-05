package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c60 extends c4 {
    public static final Parcelable.Creator<c60> CREATOR = new zcf((byte) 2);
    public final bz a;
    public final Boolean b;
    public final kjc c;
    public final gk9 d;

    public c60(String str, Boolean bool, String str2, String str3) {
        bz a;
        kjc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = bz.a(str);
            } catch (az | fk9 | fpd e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = kjc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? gk9.a(str3) : null;
    }

    public final gk9 b() {
        gk9 gk9Var = this.d;
        if (gk9Var == null) {
            gk9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return gk9.RESIDENT_KEY_REQUIRED;
            }
        }
        return gk9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c60)) {
            return false;
        }
        c60 c60Var = (c60) obj;
        if (!k3f.a(this.a, c60Var.a) || !k3f.a(this.b, c60Var.b) || !k3f.a(this.c, c60Var.c) || !k3f.a(b(), c60Var.b())) {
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
        StringBuilder p = xq8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return a10.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = q6f.r(parcel, 20293);
        String str3 = null;
        bz bzVar = this.a;
        if (bzVar == null) {
            str = null;
        } else {
            str = bzVar.a;
        }
        q6f.l(parcel, 2, str);
        q6f.a(parcel, 3, this.b);
        kjc kjcVar = this.c;
        if (kjcVar == null) {
            str2 = null;
        } else {
            str2 = kjcVar.a;
        }
        q6f.l(parcel, 4, str2);
        gk9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        q6f.l(parcel, 5, str3);
        q6f.s(parcel, r);
    }
}
