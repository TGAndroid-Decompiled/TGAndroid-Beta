package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class u53 extends c4 {
    public static final Parcelable.Creator<u53> CREATOR = new m41((byte) 14);
    public final Bundle a;

    public u53(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.b(parcel, 1, this.a);
        vcf.s(parcel, r);
    }
}
