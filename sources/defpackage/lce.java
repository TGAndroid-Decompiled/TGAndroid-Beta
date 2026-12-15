package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lce extends c4 {
    public static final Parcelable.Creator<lce> CREATOR = new m5e((byte) 27);
    public final int a;
    public final uoe b;

    public lce(int i, uoe uoeVar) {
        this.a = i;
        this.b = uoeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 3, this.b, i);
        q9f.s(parcel, r);
    }
}
