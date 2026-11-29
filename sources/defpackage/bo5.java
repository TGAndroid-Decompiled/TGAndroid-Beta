package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bo5 extends c4 {
    public static final Parcelable.Creator<bo5> CREATOR = new q6e((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public bo5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m1f.s(parcel, r);
    }
}
