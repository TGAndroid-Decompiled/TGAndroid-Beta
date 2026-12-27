package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class g66 extends c4 {
    public static final Parcelable.Creator<g66> CREATOR = new vbh((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.h(parcel, 2, this.a);
        g6h.l(parcel, 4, this.b);
        g6h.l(parcel, 5, this.c);
        g6h.h(parcel, 6, this.d);
        boolean z = this.e;
        g6h.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        g6h.l(parcel, 8, this.f);
        g6h.s(parcel, r);
    }
}
