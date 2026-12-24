package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class s1g extends c4 {
    public static final Parcelable.Creator<s1g> CREATOR = new psf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.m(parcel, 1, this.a);
        umf.g(parcel, 2, this.b);
        umf.k(parcel, 3, this.c, i);
        umf.c(parcel, 4, this.d);
        umf.s(parcel, r);
    }
}
