package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f0e extends c4 {
    public static final Parcelable.Creator<f0e> CREATOR = new xyd((byte) 3);
    public final int a;
    public final xhd b;

    public f0e(int i, xhd xhdVar) {
        this.a = i;
        this.b = xhdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.s(parcel, r);
    }
}
