package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sue extends c4 {
    public static final Parcelable.Creator<sue> CREATOR = new oue((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public sue(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return a10.k(wub.m("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.l(parcel, 2, this.b);
        q6f.l(parcel, 3, this.c);
        q6f.s(parcel, r);
    }
}
