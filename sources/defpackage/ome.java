package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ome extends c4 {
    public static final Parcelable.Creator<ome> CREATOR = new tbe((byte) 14);
    public final int a;
    public final trd b;

    public ome(int i, trd trdVar) {
        this.a = i;
        this.b = trdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.k(parcel, 3, this.b, i);
        u6f.s(parcel, r);
    }
}
