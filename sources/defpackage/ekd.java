package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class ekd extends c4 {
    public static final Parcelable.Creator<ekd> CREATOR = new pvd((byte) 4);
    public final PointF[] a;
    public final int b;

    public ekd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.o(parcel, 2, this.a, i);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9f.s(parcel, r);
    }
}
