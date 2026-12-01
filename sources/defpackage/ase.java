package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ase extends c4 {
    public static final Parcelable.Creator<ase> CREATOR = new wre((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public ase(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return m00.k(ksb.m("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.l(parcel, 2, this.b);
        u3f.l(parcel, 3, this.c);
        u3f.s(parcel, r);
    }
}
