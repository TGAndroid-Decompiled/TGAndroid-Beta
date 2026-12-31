package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rph extends e4 {
    public static final Parcelable.Creator<rph> CREATOR = new avh((byte) 1);
    public final int a;
    public final boolean b;

    public rph(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.s(parcel, r);
    }
}
