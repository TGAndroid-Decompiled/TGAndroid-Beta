package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ive extends c4 {
    public static final Parcelable.Creator<ive> CREATOR = new eve((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public ive(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return j10.k(gwb.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.l(parcel, 2, this.b);
        i7f.l(parcel, 3, this.c);
        i7f.s(parcel, r);
    }
}
