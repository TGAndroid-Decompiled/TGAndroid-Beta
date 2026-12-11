package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class f98 extends c4 {
    public static final Parcelable.Creator<f98> CREATOR = new jid((byte) 4);
    public String a;
    public le1 b;
    public UserAddress c;
    public na8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.k(parcel, 2, this.b, i);
        i7f.k(parcel, 3, this.c, i);
        i7f.k(parcel, 4, this.d, i);
        i7f.l(parcel, 5, this.e);
        i7f.b(parcel, 6, this.f);
        i7f.l(parcel, 7, this.h);
        i7f.b(parcel, 8, this.n);
        i7f.s(parcel, r);
    }
}
