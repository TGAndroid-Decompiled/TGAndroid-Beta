package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a4d extends c4 {
    public static final Parcelable.Creator<a4d> CREATOR = new uff((byte) 9);
    public String a;
    public String b;
    public y1c c;
    public ykc d;
    public ykc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.k(parcel, 4, this.c, i);
        o9f.k(parcel, 5, this.d, i);
        o9f.k(parcel, 6, this.e, i);
        o9f.s(parcel, r);
    }
}
