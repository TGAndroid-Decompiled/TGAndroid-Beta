package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fgd extends c4 {
    public static final Parcelable.Creator<fgd> CREATOR = new ukd((byte) 15);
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
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.l(parcel, 5, this.d);
        v4f.l(parcel, 6, this.e);
        v4f.l(parcel, 7, this.f);
        v4f.l(parcel, 8, this.h);
        v4f.l(parcel, 9, this.n);
        v4f.l(parcel, 10, this.r);
        boolean z = this.s;
        v4f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.l(parcel, 12, this.w);
        v4f.s(parcel, r);
    }
}
