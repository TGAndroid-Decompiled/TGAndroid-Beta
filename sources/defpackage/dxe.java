package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class dxe extends c4 {
    public static final Parcelable.Creator<dxe> CREATOR = new wre((byte) 17);
    public Bundle a;
    public ga4[] b;
    public int c;
    public bu2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.b(parcel, 1, this.a);
        u3f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        u3f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        u3f.k(parcel, 4, this.d, i);
        u3f.s(parcel, r);
    }
}
