package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lxe extends c4 {
    public static final Parcelable.Creator<lxe> CREATOR = new hxe((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public lxe(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return o40.l(j4c.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.l(parcel, 2, this.b);
        m9f.l(parcel, 3, this.c);
        m9f.s(parcel, r);
    }
}
