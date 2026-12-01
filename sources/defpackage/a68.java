package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class a68 extends c4 {
    public static final Parcelable.Creator<a68> CREATOR = new bfd((byte) 4);
    public String a;
    public pd1 b;
    public UserAddress c;
    public i78 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.k(parcel, 2, this.b, i);
        u3f.k(parcel, 3, this.c, i);
        u3f.k(parcel, 4, this.d, i);
        u3f.l(parcel, 5, this.e);
        u3f.b(parcel, 6, this.f);
        u3f.l(parcel, 7, this.h);
        u3f.b(parcel, 8, this.n);
        u3f.s(parcel, r);
    }
}
