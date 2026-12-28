package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class q85 extends c4 {
    public static final Parcelable.Creator<q85> CREATOR = new r37((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public q85(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.b(parcel, 3, this.c);
        wwh.s(parcel, r);
    }
}
