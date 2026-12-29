package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class p06 extends c4 {
    public static final Parcelable.Creator<p06> CREATOR = new w5i((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.h(parcel, 2, this.a);
        n0i.l(parcel, 4, this.b);
        n0i.l(parcel, 5, this.c);
        n0i.h(parcel, 6, this.d);
        boolean z = this.e;
        n0i.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        n0i.l(parcel, 8, this.f);
        n0i.s(parcel, r);
    }
}
