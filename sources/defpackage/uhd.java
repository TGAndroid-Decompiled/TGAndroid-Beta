package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uhd extends c4 {
    public static final Parcelable.Creator<uhd> CREATOR = new kmd((byte) 15);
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
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        q6f.l(parcel, 5, this.d);
        q6f.l(parcel, 6, this.e);
        q6f.l(parcel, 7, this.f);
        q6f.l(parcel, 8, this.h);
        q6f.l(parcel, 9, this.n);
        q6f.l(parcel, 10, this.r);
        boolean z = this.s;
        q6f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        q6f.l(parcel, 12, this.w);
        q6f.s(parcel, r);
    }
}
