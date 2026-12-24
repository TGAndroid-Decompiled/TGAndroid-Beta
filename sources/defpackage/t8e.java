package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t8e extends c4 {
    public static final Parcelable.Creator<t8e> CREATOR = new z8e((byte) 0);
    public final int a;

    public t8e(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.s(parcel, r);
    }
}
