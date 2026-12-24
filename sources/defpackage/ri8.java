package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ri8 extends c4 {
    public static final Parcelable.Creator<ri8> CREATOR = new sxd((byte) 9);
    public boolean a;
    public boolean b;
    public hg1 c;
    public boolean d;
    public y2b e;
    public ArrayList f;
    public ak8 h;
    public jnc n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        boolean z = this.a;
        umf.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        umf.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        umf.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        umf.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        umf.k(parcel, 5, this.e, i);
        umf.h(parcel, 6, this.f);
        umf.k(parcel, 7, this.h, i);
        umf.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        umf.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        umf.l(parcel, 10, this.s);
        umf.b(parcel, 11, this.w);
        umf.s(parcel, r);
    }
}
