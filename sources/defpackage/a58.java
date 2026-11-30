package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class a58 extends c4 {
    public static final Parcelable.Creator<a58> CREATOR = new bed((byte) 9);
    public boolean a;
    public boolean b;
    public ed1 c;
    public boolean d;
    public xna e;
    public ArrayList f;
    public j68 h;
    public k6c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        boolean z = this.a;
        u2f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u2f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        u2f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        u2f.k(parcel, 5, this.e, i);
        u2f.h(parcel, 6, this.f);
        u2f.k(parcel, 7, this.h, i);
        u2f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        u2f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        u2f.l(parcel, 10, this.s);
        u2f.b(parcel, 11, this.w);
        u2f.s(parcel, r);
    }
}
