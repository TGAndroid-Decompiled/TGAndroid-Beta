package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pne extends c4 {
    public static final Parcelable.Creator<pne> CREATOR = new yse((byte) 1);
    public final int a;
    public final boolean b;

    public pne(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        v4f.s(parcel, r);
    }
}
