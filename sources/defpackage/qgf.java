package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qgf extends c4 {
    public static final Parcelable.Creator<qgf> CREATOR = new kaf((byte) 11);
    public final float a;
    public final int b;

    public qgf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.s(parcel, r);
    }
}
