package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ekf extends c4 {
    public static final Parcelable.Creator<ekf> CREATOR = new ydf((byte) 11);
    public final float a;
    public final int b;

    public ekf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.s(parcel, r);
    }
}
