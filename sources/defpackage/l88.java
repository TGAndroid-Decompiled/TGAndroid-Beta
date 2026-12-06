package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class l88 extends c4 {
    public static final Parcelable.Creator<l88> CREATOR = new yhd((byte) 9);
    public boolean a;
    public boolean b;
    public ie1 c;
    public boolean d;
    public ora e;
    public ArrayList f;
    public s98 h;
    public eac n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        boolean z = this.a;
        u6f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u6f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        u6f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        u6f.k(parcel, 5, this.e, i);
        u6f.h(parcel, 6, this.f);
        u6f.k(parcel, 7, this.h, i);
        u6f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        u6f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        u6f.l(parcel, 10, this.s);
        u6f.b(parcel, 11, this.w);
        u6f.s(parcel, r);
    }
}
