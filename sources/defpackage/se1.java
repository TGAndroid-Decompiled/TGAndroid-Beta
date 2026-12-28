package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class se1 extends c4 {
    public static final Parcelable.Creator<se1> CREATOR = new u0h((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.h(parcel, 1, this.a);
        boolean z = this.b;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        wwh.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        wwh.q(parcel, 4, 4);
        parcel.writeInt(i2);
        wwh.s(parcel, r);
    }
}
