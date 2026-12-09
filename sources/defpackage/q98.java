package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class q98 extends c4 {
    public static final Parcelable.Creator<q98> CREATOR = new rid((byte) 9);
    public boolean a;
    public boolean b;
    public ne1 c;
    public boolean d;
    public ksa e;
    public ArrayList f;
    public xa8 h;
    public yac n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        boolean z = this.a;
        r7f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        r7f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        r7f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        r7f.k(parcel, 5, this.e, i);
        r7f.h(parcel, 6, this.f);
        r7f.k(parcel, 7, this.h, i);
        r7f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        r7f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        r7f.l(parcel, 10, this.s);
        r7f.b(parcel, 11, this.w);
        r7f.s(parcel, r);
    }
}
