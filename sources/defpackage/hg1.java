package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class hg1 extends c4 {
    public static final Parcelable.Creator<hg1> CREATOR = new gre((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.h(parcel, 1, this.a);
        boolean z = this.b;
        umf.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        umf.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        umf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        umf.s(parcel, r);
    }
}
