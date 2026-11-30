package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lcd extends c4 {
    public static final Parcelable.Creator<lcd> CREATOR = new zgd((byte) 15);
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
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.l(parcel, 5, this.d);
        a1f.l(parcel, 6, this.e);
        a1f.l(parcel, 7, this.f);
        a1f.l(parcel, 8, this.h);
        a1f.l(parcel, 9, this.n);
        a1f.l(parcel, 10, this.r);
        boolean z = this.s;
        a1f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        a1f.l(parcel, 12, this.w);
        a1f.s(parcel, r);
    }
}
