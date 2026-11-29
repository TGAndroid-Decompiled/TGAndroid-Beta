package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class omd extends c4 implements Parcelable {
    public static final Parcelable.Creator<omd> CREATOR = new lhd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public omd(String str, String str2, String str3) {
        hze.h(str);
        this.a = str;
        hze.h(str2);
        this.b = str2;
        hze.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof omd)) {
            return false;
        }
        omd omdVar = (omd) obj;
        if (this.a.equals(omdVar.a) && fye.a(omdVar.b, this.b) && fye.a(omdVar.c, this.c)) {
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
        return b10.k(yqb.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.s(parcel, r);
    }
}
