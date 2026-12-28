package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class gbi extends c4 {
    public static final Parcelable.Creator<gbi> CREATOR = new d2i((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.m(parcel, 1, this.a);
        wwh.g(parcel, 2, this.b);
        wwh.k(parcel, 3, this.c, i);
        wwh.c(parcel, 4, this.d);
        wwh.s(parcel, r);
    }
}
