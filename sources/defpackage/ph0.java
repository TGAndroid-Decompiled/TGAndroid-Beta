package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ph0 extends c4 {
    public static final Parcelable.Creator<ph0> CREATOR = new faf((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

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
        umf.s(parcel, r);
    }
}
