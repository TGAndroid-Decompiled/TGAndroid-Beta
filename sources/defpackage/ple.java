package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ple extends c4 {
    public static final Parcelable.Creator<ple> CREATOR = new rfe((byte) 24);
    public final int a;
    public final kfe b;

    public ple(int i, kfe kfeVar) {
        this.a = i;
        this.b = kfeVar;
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
