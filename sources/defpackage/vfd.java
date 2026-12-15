package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vfd extends c4 {
    public static final Parcelable.Creator<vfd> CREATOR = new t37((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public vfd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.l(parcel, 2, this.b);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q9f.s(parcel, r);
    }
}
