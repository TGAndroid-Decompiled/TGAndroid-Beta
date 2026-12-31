package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class p78 extends e4 {
    public static final Parcelable.Creator<p78> CREATOR = new pig((byte) 4);
    public String a;
    public de1 b;
    public UserAddress c;
    public t88 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.k(parcel, 2, this.b, i);
        o8i.k(parcel, 3, this.c, i);
        o8i.k(parcel, 4, this.d, i);
        o8i.l(parcel, 5, this.e);
        o8i.b(parcel, 6, this.f);
        o8i.l(parcel, 7, this.h);
        o8i.b(parcel, 8, this.n);
        o8i.s(parcel, r);
    }
}
