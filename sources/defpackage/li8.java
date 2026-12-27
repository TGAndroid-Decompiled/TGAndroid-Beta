package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class li8 extends c4 {
    public static final Parcelable.Creator<li8> CREATOR = new zgf((byte) 4);
    public String a;
    public ag1 b;
    public UserAddress c;
    public uj8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.k(parcel, 2, this.b, i);
        g6h.k(parcel, 3, this.c, i);
        g6h.k(parcel, 4, this.d, i);
        g6h.l(parcel, 5, this.e);
        g6h.b(parcel, 6, this.f);
        g6h.l(parcel, 7, this.h);
        g6h.b(parcel, 8, this.n);
        g6h.s(parcel, r);
    }
}
