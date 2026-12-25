package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class j0g extends c4 {
    public static final Parcelable.Creator<j0g> CREATOR = new grf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.m(parcel, 1, this.a);
        nlf.g(parcel, 2, this.b);
        nlf.k(parcel, 3, this.c, i);
        nlf.c(parcel, 4, this.d);
        nlf.s(parcel, r);
    }
}
