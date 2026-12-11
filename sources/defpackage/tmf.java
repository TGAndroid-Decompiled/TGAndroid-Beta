package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class tmf extends c4 {
    public static final Parcelable.Creator<tmf> CREATOR = new qdf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.m(parcel, 1, this.a);
        i7f.g(parcel, 2, this.b);
        i7f.k(parcel, 3, this.c, i);
        i7f.c(parcel, 4, this.d);
        i7f.s(parcel, r);
    }
}
