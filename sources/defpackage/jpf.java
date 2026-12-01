package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jpf extends c4 {
    public static final Parcelable.Creator<jpf> CREATOR = new haf((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public jpf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u3f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        u3f.s(parcel, r);
    }
}
