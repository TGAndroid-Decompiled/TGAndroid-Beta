package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class l2g extends c4 {
    public static final Parcelable.Creator<l2g> CREATOR = new r37((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public l2g(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.l(parcel, 2, this.b);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
