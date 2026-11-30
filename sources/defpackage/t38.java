package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class t38 extends c4 {
    public static final Parcelable.Creator<t38> CREATOR = new jcd((byte) 9);
    public boolean a;
    public boolean b;
    public ed1 c;
    public boolean d;
    public qma e;
    public ArrayList f;
    public b58 h;
    public d5c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        boolean z = this.a;
        a1f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        a1f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        a1f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        a1f.k(parcel, 5, this.e, i);
        a1f.h(parcel, 6, this.f);
        a1f.k(parcel, 7, this.h, i);
        a1f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        a1f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        a1f.l(parcel, 10, this.s);
        a1f.b(parcel, 11, this.w);
        a1f.s(parcel, r);
    }
}
