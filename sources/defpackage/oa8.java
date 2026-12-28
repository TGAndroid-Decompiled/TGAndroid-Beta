package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class oa8 extends c4 {
    public static final Parcelable.Creator<oa8> CREATOR = new f7g((byte) 9);
    public boolean a;
    public boolean b;
    public se1 c;
    public boolean d;
    public sra e;
    public ArrayList f;
    public pb8 h;
    public pxe n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        boolean z = this.a;
        wwh.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        wwh.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        wwh.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        wwh.k(parcel, 5, this.e, i);
        wwh.h(parcel, 6, this.f);
        wwh.k(parcel, 7, this.h, i);
        wwh.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        wwh.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        wwh.l(parcel, 10, this.s);
        wwh.b(parcel, 11, this.w);
        wwh.s(parcel, r);
    }
}
