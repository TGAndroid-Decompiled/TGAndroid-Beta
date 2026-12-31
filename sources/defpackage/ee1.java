package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ee1 extends e4 {
    public static final Parcelable.Creator<ee1> CREATOR = new cch((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.h(parcel, 1, this.a);
        boolean z = this.b;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        o8i.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        o8i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        o8i.s(parcel, r);
    }
}
