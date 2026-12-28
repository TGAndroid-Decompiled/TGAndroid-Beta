package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tgg extends c4 implements Parcelable {
    public static final Parcelable.Creator<tgg> CREATOR = new sbg((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public tgg(String str, String str2, String str3) {
        dvh.h(str);
        this.a = str;
        dvh.h(str2);
        this.b = str2;
        dvh.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tgg)) {
            return false;
        }
        tgg tggVar = (tgg) obj;
        if (this.a.equals(tggVar.a) && tth.a(tggVar.b, this.b) && tth.a(tggVar.c, this.c)) {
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
        return h50.k(emb.n("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.s(parcel, r);
    }
}
