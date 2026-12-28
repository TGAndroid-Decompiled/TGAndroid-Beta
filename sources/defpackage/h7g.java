package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h7g extends c4 {
    public static final Parcelable.Creator<h7g> CREATOR = new sbg((byte) 15);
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
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.l(parcel, 5, this.d);
        wwh.l(parcel, 6, this.e);
        wwh.l(parcel, 7, this.f);
        wwh.l(parcel, 8, this.h);
        wwh.l(parcel, 9, this.n);
        wwh.l(parcel, 10, this.r);
        boolean z = this.s;
        wwh.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        wwh.l(parcel, 12, this.w);
        wwh.s(parcel, r);
    }
}
