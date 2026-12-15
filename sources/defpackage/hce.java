package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hce extends c4 {
    public static final Parcelable.Creator<hce> CREATOR = new i5e((byte) 27);
    public final int a;
    public final qoe b;

    public hce(int i, qoe qoeVar) {
        this.a = i;
        this.b = qoeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.s(parcel, r);
    }
}
