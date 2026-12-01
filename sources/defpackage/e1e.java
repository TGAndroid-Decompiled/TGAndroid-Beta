package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class e1e extends c4 {
    public static final Parcelable.Creator<e1e> CREATOR = new wzd((byte) 3);
    public final int a;
    public final xid b;

    public e1e(int i, xid xidVar) {
        this.a = i;
        this.b = xidVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 3, this.b, i);
        u3f.s(parcel, r);
    }
}
