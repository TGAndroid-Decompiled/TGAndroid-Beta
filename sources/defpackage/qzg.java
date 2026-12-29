package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qzg extends c4 {
    public static final Parcelable.Creator<qzg> CREATOR = new pvg((byte) 12);
    public final int a;
    public final boolean b;

    public qzg(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        n0i.s(parcel, r);
    }
}
