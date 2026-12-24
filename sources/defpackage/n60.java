package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class n60 extends c4 {
    public static final Parcelable.Creator<n60> CREATOR = new fjf((byte) 2);
    public final lz a;
    public final Boolean b;
    public final voc c;
    public final jo9 d;

    public n60(String str, Boolean bool, String str2, String str3) {
        lz a;
        voc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = lz.a(str);
            } catch (io9 | kvd | kz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = voc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? jo9.a(str3) : null;
    }

    public final jo9 b() {
        jo9 jo9Var = this.d;
        if (jo9Var == null) {
            jo9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return jo9.RESIDENT_KEY_REQUIRED;
            }
        }
        return jo9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        if (!p9f.a(this.a, n60Var.a) || !p9f.a(this.b, n60Var.b) || !p9f.a(this.c, n60Var.c) || !p9f.a(b(), n60Var.b())) {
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
        StringBuilder p = vu8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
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
        int r = vcf.r(parcel, 20293);
        String str3 = null;
        lz lzVar = this.a;
        if (lzVar == null) {
            str = null;
        } else {
            str = lzVar.a;
        }
        vcf.l(parcel, 2, str);
        vcf.a(parcel, 3, this.b);
        voc vocVar = this.c;
        if (vocVar == null) {
            str2 = null;
        } else {
            str2 = vocVar.a;
        }
        vcf.l(parcel, 4, str2);
        jo9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        vcf.l(parcel, 5, str3);
        vcf.s(parcel, r);
    }
}
