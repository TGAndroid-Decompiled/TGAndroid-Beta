package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mze extends c4 {
    public static final Parcelable.Creator<mze> CREATOR = new roe((byte) 14);
    public final int a;
    public final q4e b;

    public mze(int i, q4e q4eVar) {
        this.a = i;
        this.b = q4eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.k(parcel, 3, this.b, i);
        hkf.s(parcel, r);
    }
}
