package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c4e extends c4 {
    public static final Parcelable.Creator<c4e> CREATOR = new z0e((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public c4e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.s(parcel, r);
    }
}
