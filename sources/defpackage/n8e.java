package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class n8e extends c4 {
    public static final Parcelable.Creator<n8e> CREATOR = new k5e((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public n8e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o9f.s(parcel, r);
    }
}
