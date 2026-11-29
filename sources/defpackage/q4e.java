package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class q4e extends c4 {
    public static final Parcelable.Creator<q4e> CREATOR = new rxd((byte) 27);
    public final int a;
    public final ahe b;

    public q4e(int i, ahe aheVar) {
        this.a = i;
        this.b = aheVar;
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
