package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class abg extends c4 {
    public static final Parcelable.Creator<abg> CREATOR = new img((byte) 4);
    public final PointF[] a;
    public final int b;

    public abg(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.o(parcel, 2, this.a, i);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.s(parcel, r);
    }
}
