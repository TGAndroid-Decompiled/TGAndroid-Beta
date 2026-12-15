package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rfd extends c4 {
    public static final Parcelable.Creator<rfd> CREATOR = new q37((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public rfd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.l(parcel, 2, this.b);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m9f.s(parcel, r);
    }
}
