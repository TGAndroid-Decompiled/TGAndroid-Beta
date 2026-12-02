package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class lx5 extends c4 {
    public static final Parcelable.Creator<lx5> CREATOR = new lbf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.h(parcel, 2, this.a);
        w4f.l(parcel, 4, this.b);
        w4f.l(parcel, 5, this.c);
        w4f.h(parcel, 6, this.d);
        boolean z = this.e;
        w4f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        w4f.l(parcel, 8, this.f);
        w4f.s(parcel, r);
    }
}
