package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tje extends c4 {
    public static final Parcelable.Creator<tje> CREATOR = new rfe((byte) 12);
    public final int a;
    public final boolean b;

    public tje(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        hkf.s(parcel, r);
    }
}
