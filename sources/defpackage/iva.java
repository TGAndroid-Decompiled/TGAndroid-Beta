package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class iva extends c4 {
    public static final Parcelable.Creator<iva> CREATOR = new ynd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.n(parcel, 1, this.a);
        vcf.s(parcel, r);
    }
}
