package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qje extends c4 {
    public static final Parcelable.Creator<qje> CREATOR = new d6e((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public qje(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        a1f.l(parcel, 4, this.a);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        a1f.s(parcel, r);
    }
}
