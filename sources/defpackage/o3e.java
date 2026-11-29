package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o3e extends c4 {
    public static final Parcelable.Creator<o3e> CREATOR = new rxd((byte) 24);
    public final int a;
    public final kxd b;

    public o3e(int i, kxd kxdVar) {
        this.a = i;
        this.b = kxdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.k(parcel, 3, this.b, i);
        m1f.s(parcel, r);
    }
}
