package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class fh8 extends c4 {
    public static final Parcelable.Creator<fh8> CREATOR = new evd((byte) 9);
    public boolean a;
    public boolean b;
    public hf1 c;
    public boolean d;
    public k1b e;
    public ArrayList f;
    public ni8 h;
    public flc n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        boolean z = this.a;
        hkf.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        hkf.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        hkf.k(parcel, 5, this.e, i);
        hkf.h(parcel, 6, this.f);
        hkf.k(parcel, 7, this.h, i);
        hkf.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        hkf.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        hkf.l(parcel, 10, this.s);
        hkf.b(parcel, 11, this.w);
        hkf.s(parcel, r);
    }
}
