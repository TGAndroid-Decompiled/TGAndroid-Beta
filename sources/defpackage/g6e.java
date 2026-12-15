package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g6e extends c4 {
    public static final Parcelable.Creator<g6e> CREATOR = new y4e((byte) 3);
    public final int a;
    public final znd b;

    public g6e(int i, znd zndVar) {
        this.a = i;
        this.b = zndVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 3, this.b, i);
        c9f.s(parcel, r);
    }
}
