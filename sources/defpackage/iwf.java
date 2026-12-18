package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iwf extends c4 {
    public static final Parcelable.Creator<iwf> CREATOR = new cqf((byte) 11);
    public final float a;
    public final int b;

    public iwf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.s(parcel, r);
    }
}
