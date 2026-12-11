package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fsd extends c4 implements Parcelable {
    public static final Parcelable.Creator<fsd> CREATOR = new bnd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public fsd(String str, String str2, String str3) {
        f5f.h(str);
        this.a = str;
        f5f.h(str2);
        this.b = str2;
        f5f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fsd)) {
            return false;
        }
        fsd fsdVar = (fsd) obj;
        if (this.a.equals(fsdVar.a) && d4f.a(fsdVar.b, this.b) && d4f.a(fsdVar.c, this.c)) {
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
        return j10.k(gwb.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.l(parcel, 4, this.c);
        i7f.s(parcel, r);
    }
}
