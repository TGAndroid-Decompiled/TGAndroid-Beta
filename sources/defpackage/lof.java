package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class lof extends c4 {
    public static final Parcelable.Creator<lof> CREATOR = new iff((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.m(parcel, 1, this.a);
        c9f.g(parcel, 2, this.b);
        c9f.k(parcel, 3, this.c, i);
        c9f.c(parcel, 4, this.d);
        c9f.s(parcel, r);
    }
}
