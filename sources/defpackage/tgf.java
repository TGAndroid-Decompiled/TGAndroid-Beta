package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class tgf extends c4 {
    public static final Parcelable.Creator<tgf> CREATOR = new q7f((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.m(parcel, 1, this.a);
        a1f.g(parcel, 2, this.b);
        a1f.k(parcel, 3, this.c, i);
        a1f.c(parcel, 4, this.d);
        a1f.s(parcel, r);
    }
}
