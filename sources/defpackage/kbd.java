package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kbd extends c4 {
    public static final Parcelable.Creator<kbd> CREATOR = new j17((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public kbd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.l(parcel, 2, this.b);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        w4f.s(parcel, r);
    }
}
