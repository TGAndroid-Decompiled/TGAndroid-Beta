package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class qi8 extends c4 {
    public static final Parcelable.Creator<qi8> CREATOR = new sxd((byte) 4);
    public String a;
    public gg1 b;
    public UserAddress c;
    public zj8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.k(parcel, 2, this.b, i);
        umf.k(parcel, 3, this.c, i);
        umf.k(parcel, 4, this.d, i);
        umf.l(parcel, 5, this.e);
        umf.b(parcel, 6, this.f);
        umf.l(parcel, 7, this.h);
        umf.b(parcel, 8, this.n);
        umf.s(parcel, r);
    }
}
