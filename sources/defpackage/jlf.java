package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jlf extends c4 {
    public static final Parcelable.Creator<jlf> CREATOR = new iff((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public jlf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        c9f.l(parcel, 3, this.c);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9f.s(parcel, r);
    }
}
