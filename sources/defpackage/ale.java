package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ale extends c4 {
    public static final Parcelable.Creator<ale> CREATOR = new hie((byte) 10);
    public final int a;
    public final boolean b;

    public ale(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        umf.s(parcel, r);
    }
}
