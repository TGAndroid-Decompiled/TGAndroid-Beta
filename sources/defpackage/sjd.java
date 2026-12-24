package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class sjd extends c4 {
    public static final Parcelable.Creator<sjd> CREATOR = new w47((byte) 26);
    public final List a;

    public sjd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.h(parcel, 1, this.a);
        vcf.s(parcel, r);
    }
}
