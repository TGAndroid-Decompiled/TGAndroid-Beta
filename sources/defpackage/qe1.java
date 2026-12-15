package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class qe1 extends c4 {
    public static final Parcelable.Creator<qe1> CREATOR = new hee((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.h(parcel, 1, this.a);
        boolean z = this.b;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        m9f.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        m9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        m9f.s(parcel, r);
    }
}
