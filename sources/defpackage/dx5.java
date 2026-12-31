package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class dx5 extends e4 {
    public static final Parcelable.Creator<dx5> CREATOR = new kdi((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.h(parcel, 2, this.a);
        o8i.l(parcel, 4, this.b);
        o8i.l(parcel, 5, this.c);
        o8i.h(parcel, 6, this.d);
        boolean z = this.e;
        o8i.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.l(parcel, 8, this.f);
        o8i.s(parcel, r);
    }
}
