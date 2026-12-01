package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ese extends c4 {
    public static final Parcelable.Creator<ese> CREATOR = new ase((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public ese(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return m00.k(psb.m("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.l(parcel, 3, this.c);
        y3f.s(parcel, r);
    }
}
