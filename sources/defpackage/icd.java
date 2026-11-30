package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class icd extends c4 {
    public static final Parcelable.Creator<icd> CREATOR = new zgd((byte) 13);
    public final String a;

    public icd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.s(parcel, r);
    }
}
