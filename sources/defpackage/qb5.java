package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class qb5 extends c4 {
    public static final Parcelable.Creator<qb5> CREATOR = new k97((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public qb5(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.b(parcel, 3, this.c);
        hkf.s(parcel, r);
    }
}
