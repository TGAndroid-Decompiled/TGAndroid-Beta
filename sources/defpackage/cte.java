package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cte extends c4 {
    public static final Parcelable.Creator<cte> CREATOR = new yse((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public cte(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return z00.k(ttb.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.l(parcel, 2, this.b);
        v4f.l(parcel, 3, this.c);
        v4f.s(parcel, r);
    }
}
