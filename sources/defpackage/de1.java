package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class de1 extends c4 {
    public static final Parcelable.Creator<de1> CREATOR = new q6e((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.h(parcel, 1, this.a);
        boolean z = this.b;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        m1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        m1f.s(parcel, r);
    }
}
