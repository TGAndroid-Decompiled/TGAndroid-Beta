package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cq5 extends c4 {
    public static final Parcelable.Creator<cq5> CREATOR = new y9e((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public cq5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
