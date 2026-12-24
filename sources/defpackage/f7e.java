package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f7e extends c4 implements Parcelable {
    public static final Parcelable.Creator<f7e> CREATOR = new d2e((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public f7e(String str, String str2, String str3) {
        zkf.h(str);
        this.a = str;
        zkf.h(str2);
        this.b = str2;
        zkf.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f7e)) {
            return false;
        }
        f7e f7eVar = (f7e) obj;
        if (this.a.equals(f7eVar.a) && tjf.a(f7eVar.b, this.b) && tjf.a(f7eVar.c, this.c)) {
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
        return y50.k(xyb.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        umf.s(parcel, r);
    }
}
