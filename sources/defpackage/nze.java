package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nze extends c4 {
    public static final Parcelable.Creator<nze> CREATOR = new fpe((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = this.a;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        a1f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        a1f.s(parcel, r);
    }
}
