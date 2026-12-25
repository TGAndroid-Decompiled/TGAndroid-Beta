package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mxf extends c4 {
    public static final Parcelable.Creator<mxf> CREATOR = new grf((byte) 11);
    public final float a;
    public final int b;

    public mxf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.s(parcel, r);
    }
}
