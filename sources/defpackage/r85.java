package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class r85 extends c4 {
    public static final Parcelable.Creator<r85> CREATOR = new y47((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public r85(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.b(parcel, 3, this.c);
        n0i.s(parcel, r);
    }
}
