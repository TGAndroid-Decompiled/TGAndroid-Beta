package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gud extends c4 implements Parcelable {
    public static final Parcelable.Creator<gud> CREATOR = new dpd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public gud(String str, String str2, String str3) {
        j7f.h(str);
        this.a = str;
        j7f.h(str2);
        this.b = str2;
        j7f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gud)) {
            return false;
        }
        gud gudVar = (gud) obj;
        if (this.a.equals(gudVar.a) && h6f.a(gudVar.b, this.b) && h6f.a(gudVar.c, this.c)) {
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
        return o40.l(j4c.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.s(parcel, r);
    }
}
