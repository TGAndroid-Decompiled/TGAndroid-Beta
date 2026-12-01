package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cdd extends c4 {
    public static final Parcelable.Creator<cdd> CREATOR = new hbd((byte) 11);
    public final int a;
    public final pdd b;

    public cdd(int i, pdd pddVar) {
        this.a = i;
        this.b = pddVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 2, this.b, i);
        u3f.s(parcel, r);
    }
}
