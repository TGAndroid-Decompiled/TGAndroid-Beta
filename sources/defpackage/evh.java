package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class evh extends e4 {
    public static final Parcelable.Creator<evh> CREATOR = new avh((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public evh(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return c50.k(loa.o("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.l(parcel, 3, this.c);
        o8i.s(parcel, r);
    }
}
