package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class txd extends c4 {
    public static final Parcelable.Creator<txd> CREATOR = new zvd((byte) 10);
    public final int a;

    public txd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.s(parcel, r);
    }
}
