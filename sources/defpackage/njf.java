package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class njf extends c4 {
    public static final Parcelable.Creator<njf> CREATOR = new kaf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.m(parcel, 1, this.a);
        x3f.g(parcel, 2, this.b);
        x3f.k(parcel, 3, this.c, i);
        x3f.c(parcel, 4, this.d);
        x3f.s(parcel, r);
    }
}
