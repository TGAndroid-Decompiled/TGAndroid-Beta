package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class fvd extends c4 {
    public static final Parcelable.Creator<fvd> CREATOR = new k6e((byte) 4);
    public final PointF[] a;
    public final int b;

    public fvd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.o(parcel, 2, this.a, i);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.s(parcel, r);
    }
}
