package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u3c extends c4 {
    public static final Parcelable.Creator<u3c> CREATOR = new s7f((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
