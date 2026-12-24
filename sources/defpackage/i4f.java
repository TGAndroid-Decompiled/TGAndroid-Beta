package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i4f extends c4 {
    public static final Parcelable.Creator<i4f> CREATOR = new gre((byte) 18);
    public final int a;

    public i4f(int i) {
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
