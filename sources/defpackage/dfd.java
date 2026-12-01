package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dfd extends c4 {
    public static final Parcelable.Creator<dfd> CREATOR = new rjd((byte) 15);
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
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.l(parcel, 3, this.b);
        u3f.l(parcel, 4, this.c);
        u3f.l(parcel, 5, this.d);
        u3f.l(parcel, 6, this.e);
        u3f.l(parcel, 7, this.f);
        u3f.l(parcel, 8, this.h);
        u3f.l(parcel, 9, this.n);
        u3f.l(parcel, 10, this.r);
        boolean z = this.s;
        u3f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        u3f.l(parcel, 12, this.w);
        u3f.s(parcel, r);
    }
}
