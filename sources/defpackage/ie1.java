package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ie1 extends c4 {
    public static final Parcelable.Creator<ie1> CREATOR = new tbe((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.h(parcel, 1, this.a);
        boolean z = this.b;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        u6f.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        u6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u6f.s(parcel, r);
    }
}
