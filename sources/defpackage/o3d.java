package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o3d extends c4 {
    public static final Parcelable.Creator<o3d> CREATOR = new iff((byte) 9);
    public String a;
    public String b;
    public p1c c;
    public pkc d;
    public pkc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.k(parcel, 4, this.c, i);
        c9f.k(parcel, 5, this.d, i);
        c9f.k(parcel, 6, this.e, i);
        c9f.s(parcel, r);
    }
}
