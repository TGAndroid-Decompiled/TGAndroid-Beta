package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vpe extends c4 {
    public static final Parcelable.Creator<vpe> CREATOR = new rpe((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public vpe(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return b10.k(yqb.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.l(parcel, 2, this.b);
        m1f.l(parcel, 3, this.c);
        m1f.s(parcel, r);
    }
}
