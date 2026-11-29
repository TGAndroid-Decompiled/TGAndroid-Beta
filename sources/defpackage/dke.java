package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dke extends c4 {
    public static final Parcelable.Creator<dke> CREATOR = new q6e((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public dke(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.b);
        m1f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        m1f.l(parcel, 4, this.a);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        m1f.s(parcel, r);
    }
}
