package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jvd extends c4 {
    public static final Parcelable.Creator<jvd> CREATOR = new dpd((byte) 27);
    public final int a;

    public jvd(int i) {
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
