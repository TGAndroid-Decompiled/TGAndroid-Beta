package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tid extends c4 {
    public static final Parcelable.Creator<tid> CREATOR = new ind((byte) 15);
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
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.l(parcel, 5, this.d);
        r7f.l(parcel, 6, this.e);
        r7f.l(parcel, 7, this.f);
        r7f.l(parcel, 8, this.h);
        r7f.l(parcel, 9, this.n);
        r7f.l(parcel, 10, this.r);
        boolean z = this.s;
        r7f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        r7f.l(parcel, 12, this.w);
        r7f.s(parcel, r);
    }
}
