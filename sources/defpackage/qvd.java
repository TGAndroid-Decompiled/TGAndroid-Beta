package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qvd extends c4 {
    public static final Parcelable.Creator<qvd> CREATOR = new vtd((byte) 11);
    public final int a;
    public final fwd b;

    public qvd(int i, fwd fwdVar) {
        this.a = i;
        this.b = fwdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 2, this.b, i);
        umf.s(parcel, r);
    }
}
