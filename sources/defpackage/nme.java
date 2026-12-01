package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nme extends c4 {
    public static final Parcelable.Creator<nme> CREATOR = new wre((byte) 1);
    public final int a;
    public final boolean b;

    public nme(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u3f.s(parcel, r);
    }
}
