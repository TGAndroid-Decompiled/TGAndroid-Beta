package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rjf extends c4 {
    public static final Parcelable.Creator<rjf> CREATOR = new qdf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public rjf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        i7f.l(parcel, 3, this.c);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        i7f.s(parcel, r);
    }
}
