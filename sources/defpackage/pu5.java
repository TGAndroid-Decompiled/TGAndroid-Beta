package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class pu5 extends c4 {
    public static final Parcelable.Creator<pu5> CREATOR = new q7f((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.h(parcel, 2, this.a);
        a1f.l(parcel, 4, this.b);
        a1f.l(parcel, 5, this.c);
        a1f.h(parcel, 6, this.d);
        boolean z = this.e;
        a1f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        a1f.l(parcel, 8, this.f);
        a1f.s(parcel, r);
    }
}
