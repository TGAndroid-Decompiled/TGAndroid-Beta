package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class txd extends c4 {
    public static final Parcelable.Creator<txd> CREATOR = new z8e((byte) 4);
    public final PointF[] a;
    public final int b;

    public txd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.o(parcel, 2, this.a, i);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        umf.s(parcel, r);
    }
}
