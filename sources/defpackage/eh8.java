package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class eh8 extends c4 {
    public static final Parcelable.Creator<eh8> CREATOR = new evd((byte) 4);
    public String a;
    public gf1 b;
    public UserAddress c;
    public mi8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.k(parcel, 2, this.b, i);
        hkf.k(parcel, 3, this.c, i);
        hkf.k(parcel, 4, this.d, i);
        hkf.l(parcel, 5, this.e);
        hkf.b(parcel, 6, this.f);
        hkf.l(parcel, 7, this.h);
        hkf.b(parcel, 8, this.n);
        hkf.s(parcel, r);
    }
}
