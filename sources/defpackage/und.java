package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class und extends c4 implements Parcelable {
    public static final Parcelable.Creator<und> CREATOR = new rid((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public und(String str, String str2, String str3) {
        r0f.h(str);
        this.a = str;
        r0f.h(str2);
        this.b = str2;
        r0f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof und)) {
            return false;
        }
        und undVar = (und) obj;
        if (this.a.equals(undVar.a) && nze.a(undVar.b, this.b) && nze.a(undVar.c, this.c)) {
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
        return b00.k(irb.m("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.s(parcel, r);
    }
}
