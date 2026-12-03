package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class nkf extends c4 {
    public static final Parcelable.Creator<nkf> CREATOR = new kbf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.m(parcel, 1, this.a);
        v4f.g(parcel, 2, this.b);
        v4f.k(parcel, 3, this.c, i);
        v4f.c(parcel, 4, this.d);
        v4f.s(parcel, r);
    }
}
