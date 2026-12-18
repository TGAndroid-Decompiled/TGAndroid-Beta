package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class q4e extends c4 implements Parcelable {
    public static final Parcelable.Creator<q4e> CREATOR = new pzd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public q4e(String str, String str2, String str3) {
        mif.h(str);
        this.a = str;
        mif.h(str2);
        this.b = str2;
        mif.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q4e)) {
            return false;
        }
        q4e q4eVar = (q4e) obj;
        if (this.a.equals(q4eVar.a) && ghf.a(q4eVar.b, this.b) && ghf.a(q4eVar.c, this.c)) {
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
        return y40.k(cyb.j("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.s(parcel, r);
    }
}
