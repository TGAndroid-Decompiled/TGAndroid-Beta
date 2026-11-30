package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class ced extends c4 {
    public static final Parcelable.Creator<ced> CREATOR = new opd((byte) 4);
    public final PointF[] a;
    public final int b;

    public ced(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.o(parcel, 2, this.a, i);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u2f.s(parcel, r);
    }
}
