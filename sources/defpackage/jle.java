package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jle extends c4 {
    public static final Parcelable.Creator<jle> CREATOR = new w7e((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public jle(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        u2f.l(parcel, 4, this.a);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        u2f.s(parcel, r);
    }
}
