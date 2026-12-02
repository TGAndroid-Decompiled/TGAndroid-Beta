package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bq5 extends c4 {
    public static final Parcelable.Creator<bq5> CREATOR = new z9e((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public bq5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.s(parcel, r);
    }
}
