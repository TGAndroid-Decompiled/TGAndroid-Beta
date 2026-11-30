package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class b25 extends c4 {
    public static final Parcelable.Creator<b25> CREATOR = new qy6((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public b25(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.b(parcel, 3, this.c);
        a1f.s(parcel, r);
    }
}
