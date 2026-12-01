package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class e68 extends c4 {
    public static final Parcelable.Creator<e68> CREATOR = new ffd((byte) 4);
    public String a;
    public pd1 b;
    public UserAddress c;
    public m78 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.k(parcel, 2, this.b, i);
        y3f.k(parcel, 3, this.c, i);
        y3f.k(parcel, 4, this.d, i);
        y3f.l(parcel, 5, this.e);
        y3f.b(parcel, 6, this.f);
        y3f.l(parcel, 7, this.h);
        y3f.b(parcel, 8, this.n);
        y3f.s(parcel, r);
    }
}
