package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class v68 extends c4 {
    public static final Parcelable.Creator<v68> CREATOR = new dgd((byte) 9);
    public boolean a;
    public boolean b;
    public de1 c;
    public boolean d;
    public upa e;
    public ArrayList f;
    public d88 h;
    public k8c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        boolean z = this.a;
        v4f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        v4f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        v4f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        v4f.k(parcel, 5, this.e, i);
        v4f.h(parcel, 6, this.f);
        v4f.k(parcel, 7, this.h, i);
        v4f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        v4f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        v4f.l(parcel, 10, this.s);
        v4f.b(parcel, 11, this.w);
        v4f.s(parcel, r);
    }
}
