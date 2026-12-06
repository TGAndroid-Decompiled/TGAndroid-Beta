package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gjf extends c4 {
    public static final Parcelable.Creator<gjf> CREATOR = new fdf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public gjf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        u6f.l(parcel, 3, this.c);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u6f.s(parcel, r);
    }
}
