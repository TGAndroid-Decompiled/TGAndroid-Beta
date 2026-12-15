package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c8e extends c4 {
    public static final Parcelable.Creator<c8e> CREATOR = new k5e((byte) 10);
    public final int a;
    public final boolean b;

    public c8e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o9f.s(parcel, r);
    }
}
