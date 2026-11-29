package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uf0 extends c4 {
    public static final Parcelable.Creator<uf0> CREATOR = new rpe((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.l(parcel, 5, this.d);
        m1f.l(parcel, 6, this.e);
        m1f.l(parcel, 7, this.f);
        m1f.l(parcel, 8, this.h);
        m1f.s(parcel, r);
    }
}
