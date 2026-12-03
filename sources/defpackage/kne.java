package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kne extends c4 {
    public static final Parcelable.Creator<kne> CREATOR = new y9e((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public kne(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.b);
        v4f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        v4f.l(parcel, 4, this.a);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        v4f.s(parcel, r);
    }
}
