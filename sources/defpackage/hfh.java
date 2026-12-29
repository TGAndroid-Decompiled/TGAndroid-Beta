package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hfh extends c4 {
    public static final Parcelable.Creator<hfh> CREATOR = new o4h((byte) 14);
    public final int a;
    public final nkg b;

    public hfh(int i, nkg nkgVar) {
        this.a = i;
        this.b = nkgVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 3, this.b, i);
        n0i.s(parcel, r);
    }
}
