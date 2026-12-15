package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vlf extends c4 {
    public static final Parcelable.Creator<vlf> CREATOR = new uff((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public vlf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        o9f.l(parcel, 3, this.c);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o9f.s(parcel, r);
    }
}
