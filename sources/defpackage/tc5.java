package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class tc5 extends c4 {
    public static final Parcelable.Creator<tc5> CREATOR = new oa7((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public tc5(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.b(parcel, 3, this.c);
        g6h.s(parcel, r);
    }
}
