package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class qig extends e4 {
    public static final Parcelable.Creator<qig> CREATOR = new xtg((byte) 4);
    public final PointF[] a;
    public final int b;

    public qig(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.o(parcel, 2, this.a, i);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o8i.s(parcel, r);
    }
}
