package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ree extends c4 {
    public static final Parcelable.Creator<ree> CREATOR = new u8e((byte) 24);
    public final int a;
    public final n8e b;

    public ree(int i, n8e n8eVar) {
        this.a = i;
        this.b = n8eVar;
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
