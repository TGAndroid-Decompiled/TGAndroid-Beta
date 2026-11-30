package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rdf extends c4 {
    public static final Parcelable.Creator<rdf> CREATOR = new q7f((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public rdf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        a1f.l(parcel, 3, this.c);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        a1f.s(parcel, r);
    }
}
