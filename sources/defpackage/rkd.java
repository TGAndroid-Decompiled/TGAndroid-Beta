package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class rkd extends c4 {
    public static final Parcelable.Creator<rkd> CREATOR = new dwd((byte) 4);
    public final PointF[] a;
    public final int b;

    public rkd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.o(parcel, 2, this.a, i);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q9f.s(parcel, r);
    }
}
