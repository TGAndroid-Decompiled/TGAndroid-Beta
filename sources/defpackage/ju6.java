package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ju6 extends c4 {
    public static final Parcelable.Creator<ju6> CREATOR = new s7f((byte) 10);
    public String a;
    public ku6 b;
    public iac c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.k(parcel, 3, this.b, i);
        hkf.k(parcel, 5, this.c, i);
        hkf.s(parcel, r);
    }
}
