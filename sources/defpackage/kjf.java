package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class kjf extends c4 {
    public static final Parcelable.Creator<kjf> CREATOR = new haf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.m(parcel, 1, this.a);
        u3f.g(parcel, 2, this.b);
        u3f.k(parcel, 3, this.c, i);
        u3f.c(parcel, 4, this.d);
        u3f.s(parcel, r);
    }
}
