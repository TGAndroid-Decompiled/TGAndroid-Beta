package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class e88 extends c4 {
    public static final Parcelable.Creator<e88> CREATOR = new shd((byte) 9);
    public boolean a;
    public boolean b;
    public de1 c;
    public boolean d;
    public bra e;
    public ArrayList f;
    public l98 h;
    public y9c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        boolean z = this.a;
        q6f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q6f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        q6f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        q6f.k(parcel, 5, this.e, i);
        q6f.h(parcel, 6, this.f);
        q6f.k(parcel, 7, this.h, i);
        q6f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        q6f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        q6f.l(parcel, 10, this.s);
        q6f.b(parcel, 11, this.w);
        q6f.s(parcel, r);
    }
}
