package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class fgd extends c4 {
    public static final Parcelable.Creator<fgd> CREATOR = new srd((byte) 4);
    public final PointF[] a;
    public final int b;

    public fgd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.o(parcel, 2, this.a, i);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        w4f.s(parcel, r);
    }
}
