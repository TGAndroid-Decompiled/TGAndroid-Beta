package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class d55 extends c4 {
    public static final Parcelable.Creator<d55> CREATOR = new a27((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public d55(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u6f.b(parcel, 3, this.c);
        u6f.s(parcel, r);
    }
}
