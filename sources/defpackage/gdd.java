package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gdd extends c4 {
    public static final Parcelable.Creator<gdd> CREATOR = new lbd((byte) 11);
    public final int a;
    public final tdd b;

    public gdd(int i, tdd tddVar) {
        this.a = i;
        this.b = tddVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 2, this.b, i);
        y3f.s(parcel, r);
    }
}
