package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class hf1 extends c4 {
    public static final Parcelable.Creator<hf1> CREATOR = new roe((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.h(parcel, 1, this.a);
        boolean z = this.b;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        hkf.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        hkf.s(parcel, r);
    }
}
