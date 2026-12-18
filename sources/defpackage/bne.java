package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bne extends c4 {
    public static final Parcelable.Creator<bne> CREATOR = new rfe((byte) 28);
    public final int a;
    public final String b;

    public bne(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.l(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
