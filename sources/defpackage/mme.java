package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mme extends c4 {
    public static final Parcelable.Creator<mme> CREATOR = new a9e((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public mme(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        y3f.l(parcel, 4, this.a);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        y3f.s(parcel, r);
    }
}
