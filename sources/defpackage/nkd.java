package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class nkd extends c4 {
    public static final Parcelable.Creator<nkd> CREATOR = new zvd((byte) 4);
    public final PointF[] a;
    public final int b;

    public nkd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.o(parcel, 2, this.a, i);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m9f.s(parcel, r);
    }
}
