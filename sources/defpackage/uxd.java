package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uxd extends c4 {
    public static final Parcelable.Creator<uxd> CREATOR = new d2e((byte) 15);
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
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.l(parcel, 6, this.e);
        umf.l(parcel, 7, this.f);
        umf.l(parcel, 8, this.h);
        umf.l(parcel, 9, this.n);
        umf.l(parcel, 10, this.r);
        boolean z = this.s;
        umf.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        umf.l(parcel, 12, this.w);
        umf.s(parcel, r);
    }
}
