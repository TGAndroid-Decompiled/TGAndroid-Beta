package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class hsf extends c4 {
    public static final Parcelable.Creator<hsf> CREATOR = new ejf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.m(parcel, 1, this.a);
        ucf.g(parcel, 2, this.b);
        ucf.k(parcel, 3, this.c, i);
        ucf.c(parcel, 4, this.d);
        ucf.s(parcel, r);
    }
}
