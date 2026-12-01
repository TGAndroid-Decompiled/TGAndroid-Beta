package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mgf extends c4 {
    public static final Parcelable.Creator<mgf> CREATOR = new laf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public mgf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        y3f.l(parcel, 3, this.c);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        y3f.s(parcel, r);
    }
}
