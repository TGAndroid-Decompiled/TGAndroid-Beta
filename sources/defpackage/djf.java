package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class djf extends c4 {
    public static final Parcelable.Creator<djf> CREATOR = new fjf((byte) 4);
    public final byte[] a;

    public djf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.c(parcel, 1, this.a);
        vcf.s(parcel, r);
    }
}
