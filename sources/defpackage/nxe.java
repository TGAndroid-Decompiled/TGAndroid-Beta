package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nxe extends c4 {
    public static final Parcelable.Creator<nxe> CREATOR = new jxe((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public nxe(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return o40.l(l4c.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.l(parcel, 2, this.b);
        o9f.l(parcel, 3, this.c);
        o9f.s(parcel, r);
    }
}
