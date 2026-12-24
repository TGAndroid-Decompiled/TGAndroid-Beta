package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lle extends c4 {
    public static final Parcelable.Creator<lle> CREATOR = new hie((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public lle(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.s(parcel, r);
    }
}
