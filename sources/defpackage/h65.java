package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class h65 extends c4 {
    public static final Parcelable.Creator<h65> CREATOR = new s27((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public h65(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.b(parcel, 3, this.c);
        i7f.s(parcel, r);
    }
}
