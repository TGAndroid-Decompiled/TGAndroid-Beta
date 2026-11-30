package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u4e extends c4 {
    public static final Parcelable.Creator<u4e> CREATOR = new xyd((byte) 24);
    public final int a;
    public final qyd b;

    public u4e(int i, qyd qydVar) {
        this.a = i;
        this.b = qydVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.s(parcel, r);
    }
}
