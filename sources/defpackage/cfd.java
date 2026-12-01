package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class cfd extends c4 {
    public static final Parcelable.Creator<cfd> CREATOR = new oqd((byte) 4);
    public final PointF[] a;
    public final int b;

    public cfd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.o(parcel, 2, this.a, i);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u3f.s(parcel, r);
    }
}
