package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hbe extends c4 {
    public static final Parcelable.Creator<hbe> CREATOR = new k5e((byte) 24);
    public final int a;
    public final d5e b;

    public hbe(int i, d5e d5eVar) {
        this.a = i;
        this.b = d5eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 3, this.b, i);
        o9f.s(parcel, r);
    }
}
