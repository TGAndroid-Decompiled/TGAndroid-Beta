package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class abe extends c4 {
    public static final Parcelable.Creator<abe> CREATOR = new u8e((byte) 8);
    public final int a;
    public final ParcelFileDescriptor b;

    public abe(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.k(parcel, 3, this.b, i);
        vcf.s(parcel, r);
    }
}
