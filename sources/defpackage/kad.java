package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kad extends c4 {
    public static final Parcelable.Creator<kad> CREATOR = new p8d((byte) 11);
    public final int a;
    public final xad b;

    public kad(int i, xad xadVar) {
        this.a = i;
        this.b = xadVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 2, this.b, i);
        a1f.s(parcel, r);
    }
}
