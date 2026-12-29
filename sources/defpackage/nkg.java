package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nkg extends c4 implements Parcelable {
    public static final Parcelable.Creator<nkg> CREATOR = new mfg((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public nkg(String str, String str2, String str3) {
        ryh.h(str);
        this.a = str;
        ryh.h(str2);
        this.b = str2;
        ryh.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nkg)) {
            return false;
        }
        nkg nkgVar = (nkg) obj;
        if (this.a.equals(nkgVar.a) && kxh.a(nkgVar.b, this.b) && kxh.a(nkgVar.c, this.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String str = this.a;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String trim = str.trim();
        int length = trim.length();
        if (length > 25) {
            trim = trim.substring(0, 10) + "..." + trim.substring(length - 10, length) + "::" + i;
        }
        return h50.k(mob.n("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.s(parcel, r);
    }
}
