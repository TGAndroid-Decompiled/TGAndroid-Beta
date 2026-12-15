package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jre extends c4 {
    public static final Parcelable.Creator<jre> CREATOR = new xde((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public jre(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.b);
        c9f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        c9f.l(parcel, 4, this.a);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        c9f.s(parcel, r);
    }
}
