package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class trd extends c4 implements Parcelable {
    public static final Parcelable.Creator<trd> CREATOR = new pmd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public trd(String str, String str2, String str3) {
        r4f.h(str);
        this.a = str;
        r4f.h(str2);
        this.b = str2;
        r4f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof trd)) {
            return false;
        }
        trd trdVar = (trd) obj;
        if (this.a.equals(trdVar.a) && o3f.a(trdVar.b, this.b) && o3f.a(trdVar.c, this.c)) {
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
        return f10.k(pvb.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.s(parcel, r);
    }
}
