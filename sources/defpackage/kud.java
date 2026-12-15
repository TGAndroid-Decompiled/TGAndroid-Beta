package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kud extends c4 implements Parcelable {
    public static final Parcelable.Creator<kud> CREATOR = new hpd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public kud(String str, String str2, String str3) {
        n7f.h(str);
        this.a = str;
        n7f.h(str2);
        this.b = str2;
        n7f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kud)) {
            return false;
        }
        kud kudVar = (kud) obj;
        if (this.a.equals(kudVar.a) && l6f.a(kudVar.b, this.b) && l6f.a(kudVar.c, this.c)) {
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
        return o40.l(n4c.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        q9f.s(parcel, r);
    }
}
