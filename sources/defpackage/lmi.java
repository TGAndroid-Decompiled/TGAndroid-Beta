package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class lmi extends e4 {
    public static final Parcelable.Creator<lmi> CREATOR = new kdi((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.m(parcel, 1, this.a);
        o8i.g(parcel, 2, this.b);
        o8i.k(parcel, 3, this.c, i);
        o8i.c(parcel, 4, this.d);
        o8i.s(parcel, r);
    }
}
