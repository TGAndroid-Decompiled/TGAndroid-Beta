package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jaf extends c4 {
    public static final Parcelable.Creator<jaf> CREATOR = new faf((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public jaf(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return y50.k(xyb.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.l(parcel, 2, this.b);
        umf.l(parcel, 3, this.c);
        umf.s(parcel, r);
    }
}
