package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gpe extends c4 {
    public static final Parcelable.Creator<gpe> CREATOR = new hie((byte) 27);
    public final int a;
    public final o1f b;

    public gpe(int i, o1f o1fVar) {
        this.a = i;
        this.b = o1fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 3, this.b, i);
        umf.s(parcel, r);
    }
}
