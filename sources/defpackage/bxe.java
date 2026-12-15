package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bxe extends c4 {
    public static final Parcelable.Creator<bxe> CREATOR = new xwe((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public bxe(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return o40.l(c4c.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.l(parcel, 2, this.b);
        c9f.l(parcel, 3, this.c);
        c9f.s(parcel, r);
    }
}
