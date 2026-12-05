package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class cmf extends c4 {
    public static final Parcelable.Creator<cmf> CREATOR = new zcf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.m(parcel, 1, this.a);
        q6f.g(parcel, 2, this.b);
        q6f.k(parcel, 3, this.c, i);
        q6f.c(parcel, 4, this.d);
        q6f.s(parcel, r);
    }
}
