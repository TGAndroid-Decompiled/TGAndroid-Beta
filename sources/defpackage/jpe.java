package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jpe extends c4 {
    public static final Parcelable.Creator<jpe> CREATOR = new fpe((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public jpe(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return b00.k(mqb.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.l(parcel, 2, this.b);
        a1f.l(parcel, 3, this.c);
        a1f.s(parcel, r);
    }
}
