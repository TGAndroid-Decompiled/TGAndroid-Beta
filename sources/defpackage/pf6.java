package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pf6 extends c4 {
    public static final Parcelable.Creator<pf6> CREATOR = new vcd((byte) 8);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public pf6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m1f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        m1f.s(parcel, r);
    }
}
