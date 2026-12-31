package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class unh extends e4 {
    public static final Parcelable.Creator<unh> CREATOR = new cch((byte) 16);
    public final int a;
    public final String b;

    public unh(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.l(parcel, 3, this.b);
        o8i.s(parcel, r);
    }
}
