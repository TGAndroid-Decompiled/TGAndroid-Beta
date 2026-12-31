package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dsg extends e4 implements Parcelable {
    public static final Parcelable.Creator<dsg> CREATOR = new bng((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public dsg(String str, String str2, String str3) {
        z6i.h(str);
        this.a = str;
        z6i.h(str2);
        this.b = str2;
        z6i.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dsg)) {
            return false;
        }
        dsg dsgVar = (dsg) obj;
        if (this.a.equals(dsgVar.a) && t5i.a(dsgVar.b, this.b) && t5i.a(dsgVar.c, this.c)) {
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
        return c50.k(loa.o("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.s(parcel, r);
    }
}
