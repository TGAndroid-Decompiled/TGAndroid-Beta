package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i5i extends e4 {
    public static final Parcelable.Creator<i5i> CREATOR = new avh((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = this.a;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        o8i.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.s(parcel, r);
    }
}
