package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f3f extends c4 {
    public static final Parcelable.Creator<f3f> CREATOR = new roe((byte) 27);
    public final int a;
    public final int b;

    public f3f(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.s(parcel, r);
    }
}
