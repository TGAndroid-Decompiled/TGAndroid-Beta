package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lgf extends c4 {
    public static final Parcelable.Creator<lgf> CREATOR = new kaf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public lgf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        x3f.l(parcel, 3, this.c);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        x3f.s(parcel, r);
    }
}
