package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class a75 extends c4 {
    public static final Parcelable.Creator<a75> CREATOR = new r37((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public a75(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o9f.b(parcel, 3, this.c);
        o9f.s(parcel, r);
    }
}
