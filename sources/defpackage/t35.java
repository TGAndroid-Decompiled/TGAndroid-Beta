package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class t35 extends c4 {
    public static final Parcelable.Creator<t35> CREATOR = new p07((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public t35(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.b(parcel, 3, this.c);
        y3f.s(parcel, r);
    }
}
