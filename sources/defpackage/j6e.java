package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j6e extends c4 {
    public static final Parcelable.Creator<j6e> CREATOR = new g3e((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public j6e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.s(parcel, r);
    }
}
