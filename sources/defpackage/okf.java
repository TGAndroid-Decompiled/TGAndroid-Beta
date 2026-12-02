package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class okf extends c4 {
    public static final Parcelable.Creator<okf> CREATOR = new lbf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.m(parcel, 1, this.a);
        w4f.g(parcel, 2, this.b);
        w4f.k(parcel, 3, this.c, i);
        w4f.c(parcel, 4, this.d);
        w4f.s(parcel, r);
    }
}
