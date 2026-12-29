package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qnh extends c4 {
    public static final Parcelable.Creator<qnh> CREATOR = new mnh((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public qnh(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return h50.k(mob.n("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.l(parcel, 2, this.b);
        n0i.l(parcel, 3, this.c);
        n0i.s(parcel, r);
    }
}
