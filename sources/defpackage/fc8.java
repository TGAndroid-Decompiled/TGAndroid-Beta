package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class fc8 extends c4 {
    public static final Parcelable.Creator<fc8> CREATOR = new zag((byte) 4);
    public String a;
    public se1 b;
    public UserAddress c;
    public id8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.k(parcel, 2, this.b, i);
        n0i.k(parcel, 3, this.c, i);
        n0i.k(parcel, 4, this.d, i);
        n0i.l(parcel, 5, this.e);
        n0i.b(parcel, 6, this.f);
        n0i.l(parcel, 7, this.h);
        n0i.b(parcel, 8, this.n);
        n0i.s(parcel, r);
    }
}
