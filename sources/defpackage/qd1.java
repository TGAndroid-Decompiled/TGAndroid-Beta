package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class qd1 extends c4 {
    public static final Parcelable.Creator<qd1> CREATOR = new w8e((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.h(parcel, 1, this.a);
        boolean z = this.b;
        u3f.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        u3f.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        u3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u3f.s(parcel, r);
    }
}
