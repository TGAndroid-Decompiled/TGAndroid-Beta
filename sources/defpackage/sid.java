package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class sid extends c4 {
    public static final Parcelable.Creator<sid> CREATOR = new eud((byte) 4);
    public final PointF[] a;
    public final int b;

    public sid(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.o(parcel, 2, this.a, i);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        r7f.s(parcel, r);
    }
}
