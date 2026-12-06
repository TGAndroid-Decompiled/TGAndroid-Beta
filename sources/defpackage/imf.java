package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class imf extends c4 {
    public static final Parcelable.Creator<imf> CREATOR = new fdf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.m(parcel, 1, this.a);
        u6f.g(parcel, 2, this.b);
        u6f.k(parcel, 3, this.c, i);
        u6f.c(parcel, 4, this.d);
        u6f.s(parcel, r);
    }
}
