package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lsd extends c4 implements Parcelable {
    public static final Parcelable.Creator<lsd> CREATOR = new ind((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public lsd(String str, String str2, String str3) {
        o5f.h(str);
        this.a = str;
        o5f.h(str2);
        this.b = str2;
        o5f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lsd)) {
            return false;
        }
        lsd lsdVar = (lsd) obj;
        if (this.a.equals(lsdVar.a) && m4f.a(lsdVar.b, this.b) && m4f.a(lsdVar.c, this.c)) {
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
        return k10.k(kwb.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.s(parcel, r);
    }
}
