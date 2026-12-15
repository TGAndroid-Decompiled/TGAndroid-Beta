package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class vof extends c4 {
    public static final Parcelable.Creator<vof> CREATOR = new sff((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.m(parcel, 1, this.a);
        m9f.g(parcel, 2, this.b);
        m9f.k(parcel, 3, this.c, i);
        m9f.c(parcel, 4, this.d);
        m9f.s(parcel, r);
    }
}
