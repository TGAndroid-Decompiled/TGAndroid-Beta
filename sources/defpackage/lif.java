package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class lif extends c4 {
    public static final Parcelable.Creator<lif> CREATOR = new i9f((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.m(parcel, 1, this.a);
        u2f.g(parcel, 2, this.b);
        u2f.k(parcel, 3, this.c, i);
        u2f.c(parcel, 4, this.d);
        u2f.s(parcel, r);
    }
}
