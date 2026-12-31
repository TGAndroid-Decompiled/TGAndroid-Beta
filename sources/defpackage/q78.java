package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class q78 extends e4 {
    public static final Parcelable.Creator<q78> CREATOR = new pig((byte) 9);
    public boolean a;
    public boolean b;
    public ee1 c;
    public boolean d;
    public tma e;
    public ArrayList f;
    public u88 h;
    public c9f n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        boolean z = this.a;
        o8i.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        o8i.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        o8i.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        o8i.k(parcel, 5, this.e, i);
        o8i.h(parcel, 6, this.f);
        o8i.k(parcel, 7, this.h, i);
        o8i.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        o8i.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        o8i.l(parcel, 10, this.s);
        o8i.b(parcel, 11, this.w);
        o8i.s(parcel, r);
    }
}
