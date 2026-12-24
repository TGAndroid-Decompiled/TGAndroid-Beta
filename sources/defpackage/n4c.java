package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class n4c extends c4 {
    public static final Parcelable.Creator<n4c> CREATOR = new t0f((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        long j = this.a;
        vcf.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        vcf.q(parcel, 3, 8);
        parcel.writeLong(j2);
        vcf.s(parcel, r);
    }
}
