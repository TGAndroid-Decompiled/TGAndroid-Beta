package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i7d extends c4 {
    public static final Parcelable.Creator<i7d> CREATOR = new ejf((byte) 9);
    public String a;
    public String b;
    public n4c c;
    public snc d;
    public snc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.k(parcel, 4, this.c, i);
        ucf.k(parcel, 5, this.d, i);
        ucf.k(parcel, 6, this.e, i);
        ucf.s(parcel, r);
    }
}
