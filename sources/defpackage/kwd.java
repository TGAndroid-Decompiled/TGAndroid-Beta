package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class kwd extends c4 {
    public static final Parcelable.Creator<kwd> CREATOR = new q7e((byte) 4);
    public final PointF[] a;
    public final int b;

    public kwd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.o(parcel, 2, this.a, i);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        nlf.s(parcel, r);
    }
}
