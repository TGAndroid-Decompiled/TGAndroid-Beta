package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class ahf extends c4 {
    public static final Parcelable.Creator<ahf> CREATOR = new gsf((byte) 4);
    public final PointF[] a;
    public final int b;

    public ahf(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.o(parcel, 2, this.a, i);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        g6h.s(parcel, r);
    }
}
