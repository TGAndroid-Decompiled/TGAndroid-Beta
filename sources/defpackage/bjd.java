package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bjd extends c4 {
    public static final Parcelable.Creator<bjd> CREATOR = new w47((byte) 21);
    public final String a;

    public bjd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.s(parcel, r);
    }
}
