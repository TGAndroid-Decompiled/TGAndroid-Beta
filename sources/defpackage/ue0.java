package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ue0 extends c4 {
    public static final Parcelable.Creator<ue0> CREATOR = new xqe((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.l(parcel, 5, this.d);
        u2f.l(parcel, 6, this.e);
        u2f.l(parcel, 7, this.f);
        u2f.l(parcel, 8, this.h);
        u2f.s(parcel, r);
    }
}
