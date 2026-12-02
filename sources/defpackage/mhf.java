package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mhf extends c4 {
    public static final Parcelable.Creator<mhf> CREATOR = new lbf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public mhf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        w4f.l(parcel, 3, this.c);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        w4f.s(parcel, r);
    }
}
