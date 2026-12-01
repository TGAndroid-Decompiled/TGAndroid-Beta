package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c3e extends c4 {
    public static final Parcelable.Creator<c3e> CREATOR = new zzd((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public c3e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        x3f.s(parcel, r);
    }
}
