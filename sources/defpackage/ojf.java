package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class ojf extends c4 {
    public static final Parcelable.Creator<ojf> CREATOR = new laf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.m(parcel, 1, this.a);
        y3f.g(parcel, 2, this.b);
        y3f.k(parcel, 3, this.c, i);
        y3f.c(parcel, 4, this.d);
        y3f.s(parcel, r);
    }
}
