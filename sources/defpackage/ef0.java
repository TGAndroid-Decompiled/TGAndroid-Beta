package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ef0 extends c4 {
    public static final Parcelable.Creator<ef0> CREATOR = new wre((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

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
        u3f.s(parcel, r);
    }
}
