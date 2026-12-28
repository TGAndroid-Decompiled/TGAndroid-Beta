package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class o06 extends c4 {
    public static final Parcelable.Creator<o06> CREATOR = new d2i((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.h(parcel, 2, this.a);
        wwh.l(parcel, 4, this.b);
        wwh.l(parcel, 5, this.c);
        wwh.h(parcel, 6, this.d);
        boolean z = this.e;
        wwh.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        wwh.l(parcel, 8, this.f);
        wwh.s(parcel, r);
    }
}
