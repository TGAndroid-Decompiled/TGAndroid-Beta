package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class m8g extends c4 {
    public static final Parcelable.Creator<m8g> CREATOR = new n1g((byte) 27);
    public final int a;
    public final ukg b;

    public m8g(int i, ukg ukgVar) {
        this.a = i;
        this.b = ukgVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.k(parcel, 3, this.b, i);
        g6h.s(parcel, r);
    }
}
