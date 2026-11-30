package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ko5 extends c4 {
    public static final Parcelable.Creator<ko5> CREATOR = new w7e((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public ko5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
