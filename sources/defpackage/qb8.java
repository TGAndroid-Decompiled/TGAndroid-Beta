package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class qb8 extends c4 {
    public static final Parcelable.Creator<qb8> CREATOR = new dkd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        c9f.b(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
