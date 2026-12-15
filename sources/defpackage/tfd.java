package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tfd extends c4 {
    public static final Parcelable.Creator<tfd> CREATOR = new r37((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public tfd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.l(parcel, 2, this.b);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o9f.s(parcel, r);
    }
}
