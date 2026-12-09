package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qve extends c4 {
    public static final Parcelable.Creator<qve> CREATOR = new mve((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public qve(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return k10.k(kwb.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.l(parcel, 2, this.b);
        r7f.l(parcel, 3, this.c);
        r7f.s(parcel, r);
    }
}
