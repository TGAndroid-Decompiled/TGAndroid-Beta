package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dbf extends c4 {
    public static final Parcelable.Creator<dbf> CREATOR = new t0f((byte) 20);
    public final byte[] a;

    public dbf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.c(parcel, 2, this.a);
        vcf.s(parcel, r);
    }
}
