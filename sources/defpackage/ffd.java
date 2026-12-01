package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class ffd extends c4 {
    public static final Parcelable.Creator<ffd> CREATOR = new rqd((byte) 4);
    public final PointF[] a;
    public final int b;

    public ffd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.o(parcel, 2, this.a, i);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        x3f.s(parcel, r);
    }
}
