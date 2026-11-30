package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p7d extends c4 {
    public static final Parcelable.Creator<p7d> CREATOR = new qy6((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public p7d(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.l(parcel, 2, this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        a1f.s(parcel, r);
    }
}
