package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class e6f extends c4 {
    public static final Parcelable.Creator<e6f> CREATOR = new t0f((byte) 19);
    public final boolean a;

    public e6f(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        vcf.s(parcel, r);
    }
}
