package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class ka8 extends c4 {
    public static final Parcelable.Creator<ka8> CREATOR = new mkd((byte) 4);
    public String a;
    public pe1 b;
    public UserAddress c;
    public sb8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.k(parcel, 2, this.b, i);
        m9f.k(parcel, 3, this.c, i);
        m9f.k(parcel, 4, this.d, i);
        m9f.l(parcel, 5, this.e);
        m9f.b(parcel, 6, this.f);
        m9f.l(parcel, 7, this.h);
        m9f.b(parcel, 8, this.n);
        m9f.s(parcel, r);
    }
}
