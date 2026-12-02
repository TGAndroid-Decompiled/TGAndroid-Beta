package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dte extends c4 {
    public static final Parcelable.Creator<dte> CREATOR = new zse((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public dte(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return z00.k(utb.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.l(parcel, 2, this.b);
        w4f.l(parcel, 3, this.c);
        w4f.s(parcel, r);
    }
}
