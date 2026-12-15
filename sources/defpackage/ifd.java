package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ifd extends c4 {
    public static final Parcelable.Creator<ifd> CREATOR = new n37((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public ifd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.l(parcel, 2, this.b);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9f.s(parcel, r);
    }
}
