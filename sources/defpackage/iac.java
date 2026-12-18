package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iac extends c4 {
    public static final Parcelable.Creator<iac> CREATOR = new s7f((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        long j = this.a;
        hkf.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        hkf.q(parcel, 3, 8);
        parcel.writeLong(j2);
        hkf.s(parcel, r);
    }
}
