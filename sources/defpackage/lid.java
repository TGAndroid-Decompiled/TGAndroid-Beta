package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lid extends c4 {
    public static final Parcelable.Creator<lid> CREATOR = new bnd((byte) 15);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public boolean s;
    public String w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.l(parcel, 4, this.c);
        i7f.l(parcel, 5, this.d);
        i7f.l(parcel, 6, this.e);
        i7f.l(parcel, 7, this.f);
        i7f.l(parcel, 8, this.h);
        i7f.l(parcel, 9, this.n);
        i7f.l(parcel, 10, this.r);
        boolean z = this.s;
        i7f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        i7f.l(parcel, 12, this.w);
        i7f.s(parcel, r);
    }
}
