package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rt9 extends c4 {
    public static final Parcelable.Creator<rt9> CREATOR = new shd((byte) 17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public rt9(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        q6f.s(parcel, r);
    }
}
