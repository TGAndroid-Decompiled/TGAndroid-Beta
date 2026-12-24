package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r4f extends c4 {
    public static final Parcelable.Creator<r4f> CREATOR = new gre((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public r4f(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.b);
        umf.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        umf.l(parcel, 4, this.a);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        umf.s(parcel, r);
    }
}
