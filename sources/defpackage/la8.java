package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class la8 extends c4 {
    public static final Parcelable.Creator<la8> CREATOR = new mkd((byte) 9);
    public boolean a;
    public boolean b;
    public qe1 c;
    public boolean d;
    public ota e;
    public ArrayList f;
    public tb8 h;
    public scc n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        boolean z = this.a;
        m9f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        m9f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        m9f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        m9f.k(parcel, 5, this.e, i);
        m9f.h(parcel, 6, this.f);
        m9f.k(parcel, 7, this.h, i);
        m9f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        m9f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        m9f.l(parcel, 10, this.s);
        m9f.b(parcel, 11, this.w);
        m9f.s(parcel, r);
    }
}
