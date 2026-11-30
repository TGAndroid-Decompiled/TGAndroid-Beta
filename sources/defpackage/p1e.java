package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p1e extends c4 {
    public static final Parcelable.Creator<p1e> CREATOR = new xyd((byte) 10);
    public final int a;
    public final boolean b;

    public p1e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u2f.s(parcel, r);
    }
}
