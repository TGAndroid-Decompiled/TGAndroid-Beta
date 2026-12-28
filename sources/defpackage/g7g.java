package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class g7g extends c4 {
    public static final Parcelable.Creator<g7g> CREATOR = new oig((byte) 4);
    public final PointF[] a;
    public final int b;

    public g7g(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.o(parcel, 2, this.a, i);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        wwh.s(parcel, r);
    }
}
