package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g1f extends c4 {
    public static final Parcelable.Creator<g1f> CREATOR = new xqe((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = this.a;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        u2f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        u2f.s(parcel, r);
    }
}
