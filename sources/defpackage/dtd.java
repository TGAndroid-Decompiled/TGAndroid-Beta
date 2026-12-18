package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dtd extends c4 {
    public static final Parcelable.Creator<dtd> CREATOR = new ird((byte) 11);
    public final int a;
    public final std b;

    public dtd(int i, std stdVar) {
        this.a = i;
        this.b = stdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.k(parcel, 2, this.b, i);
        hkf.s(parcel, r);
    }
}
