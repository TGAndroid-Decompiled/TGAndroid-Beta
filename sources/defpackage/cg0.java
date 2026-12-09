package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new mve((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.l(parcel, 5, this.d);
        r7f.l(parcel, 6, this.e);
        r7f.l(parcel, 7, this.f);
        r7f.l(parcel, 8, this.h);
        r7f.s(parcel, r);
    }
}
