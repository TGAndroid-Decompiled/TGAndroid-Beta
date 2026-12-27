package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ptg extends c4 {
    public static final Parcelable.Creator<ptg> CREATOR = new ltg((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public ptg(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return w50.k(ayb.m("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.l(parcel, 2, this.b);
        g6h.l(parcel, 3, this.c);
        g6h.s(parcel, r);
    }
}
