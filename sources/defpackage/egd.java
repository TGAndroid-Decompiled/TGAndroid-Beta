package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class egd extends c4 {
    public static final Parcelable.Creator<egd> CREATOR = new rrd((byte) 4);
    public final PointF[] a;
    public final int b;

    public egd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.o(parcel, 2, this.a, i);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.s(parcel, r);
    }
}
