package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mph extends e4 {
    public static final Parcelable.Creator<mph> CREATOR = new cch((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public mph(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.b);
        o8i.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        o8i.l(parcel, 4, this.a);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        o8i.s(parcel, r);
    }
}
