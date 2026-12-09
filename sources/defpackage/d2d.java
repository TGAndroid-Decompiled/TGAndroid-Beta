package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d2d extends c4 {
    public static final Parcelable.Creator<d2d> CREATOR = new ydf((byte) 9);
    public String a;
    public String b;
    public d0c c;
    public gjc d;
    public gjc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.k(parcel, 4, this.c, i);
        r7f.k(parcel, 5, this.d, i);
        r7f.k(parcel, 6, this.e, i);
        r7f.s(parcel, r);
    }
}
