package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ele extends c4 {
    public static final Parcelable.Creator<ele> CREATOR = new q6e((byte) 27);
    public final int a;
    public final int b;

    public ele(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.s(parcel, r);
    }
}
