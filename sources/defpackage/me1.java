package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class me1 extends c4 {
    public static final Parcelable.Creator<me1> CREATOR = new fce((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.h(parcel, 1, this.a);
        boolean z = this.b;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        i7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        i7f.s(parcel, r);
    }
}
