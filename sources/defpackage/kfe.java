package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class kfe extends c4 {
    public static final Parcelable.Creator<kfe> CREATOR = new u8e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public kfe(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.k(parcel, 3, this.b, i | 1);
        vcf.s(parcel, r);
    }
}
