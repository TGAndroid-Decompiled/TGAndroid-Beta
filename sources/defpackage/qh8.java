package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class qh8 extends c4 {
    public static final Parcelable.Creator<qh8> CREATOR = new jwd((byte) 4);
    public String a;
    public eg1 b;
    public UserAddress c;
    public xi8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.k(parcel, 2, this.b, i);
        nlf.k(parcel, 3, this.c, i);
        nlf.k(parcel, 4, this.d, i);
        nlf.l(parcel, 5, this.e);
        nlf.b(parcel, 6, this.f);
        nlf.l(parcel, 7, this.h);
        nlf.b(parcel, 8, this.n);
        nlf.s(parcel, r);
    }
}
