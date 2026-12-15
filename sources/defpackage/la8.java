package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class la8 extends c4 {
    public static final Parcelable.Creator<la8> CREATOR = new okd((byte) 4);
    public String a;
    public pe1 b;
    public UserAddress c;
    public tb8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.k(parcel, 2, this.b, i);
        o9f.k(parcel, 3, this.c, i);
        o9f.k(parcel, 4, this.d, i);
        o9f.l(parcel, 5, this.e);
        o9f.b(parcel, 6, this.f);
        o9f.l(parcel, 7, this.h);
        o9f.b(parcel, 8, this.n);
        o9f.s(parcel, r);
    }
}
