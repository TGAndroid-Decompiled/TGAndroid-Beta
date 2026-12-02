package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ce1 extends c4 {
    public static final Parcelable.Creator<ce1> CREATOR = new z9e((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.h(parcel, 1, this.a);
        boolean z = this.b;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        w4f.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        w4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        w4f.s(parcel, r);
    }
}
