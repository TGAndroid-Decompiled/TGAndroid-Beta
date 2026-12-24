package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qyf extends c4 {
    public static final Parcelable.Creator<qyf> CREATOR = new psf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public qyf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        umf.l(parcel, 3, this.c);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        umf.s(parcel, r);
    }
}
