package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bre extends c4 {
    public static final Parcelable.Creator<bre> CREATOR = new xqe((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public bre(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return b00.k(irb.m("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.l(parcel, 2, this.b);
        u2f.l(parcel, 3, this.c);
        u2f.s(parcel, r);
    }
}
