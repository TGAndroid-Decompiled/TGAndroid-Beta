package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class b68 extends c4 {
    public static final Parcelable.Creator<b68> CREATOR = new bfd((byte) 9);
    public boolean a;
    public boolean b;
    public qd1 c;
    public boolean d;
    public bpa e;
    public ArrayList f;
    public j78 h;
    public m7c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        boolean z = this.a;
        u3f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        u3f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u3f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        u3f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        u3f.k(parcel, 5, this.e, i);
        u3f.h(parcel, 6, this.f);
        u3f.k(parcel, 7, this.h, i);
        u3f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        u3f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        u3f.l(parcel, 10, this.s);
        u3f.b(parcel, 11, this.w);
        u3f.s(parcel, r);
    }
}
