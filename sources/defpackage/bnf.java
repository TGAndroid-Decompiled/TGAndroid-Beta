package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
public final class bnf extends c4 {
    public static final Parcelable.Creator<bnf> CREATOR = new ydf((byte) 17);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.m(parcel, 1, this.a);
        r7f.g(parcel, 2, this.b);
        r7f.k(parcel, 3, this.c, i);
        r7f.c(parcel, 4, this.d);
        r7f.s(parcel, r);
    }
}
