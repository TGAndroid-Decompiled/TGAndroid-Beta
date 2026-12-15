package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ts5 extends c4 {
    public static final Parcelable.Creator<ts5> CREATOR = new lee((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public ts5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q9f.s(parcel, r);
    }
}
