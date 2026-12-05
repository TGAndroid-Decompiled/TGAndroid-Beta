package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class thd extends c4 {
    public static final Parcelable.Creator<thd> CREATOR = new htd((byte) 4);
    public final PointF[] a;
    public final int b;

    public thd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.o(parcel, 2, this.a, i);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.s(parcel, r);
    }
}
