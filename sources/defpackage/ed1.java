package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ed1 extends c4 {
    public static final Parcelable.Creator<ed1> CREATOR = new d6e((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.h(parcel, 1, this.a);
        boolean z = this.b;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        a1f.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        a1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        a1f.s(parcel, r);
    }
}
