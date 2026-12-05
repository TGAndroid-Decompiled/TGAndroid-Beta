package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class d88 extends c4 {
    public static final Parcelable.Creator<d88> CREATOR = new shd((byte) 4);
    public String a;
    public ce1 b;
    public UserAddress c;
    public k98 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.k(parcel, 2, this.b, i);
        q6f.k(parcel, 3, this.c, i);
        q6f.k(parcel, 4, this.d, i);
        q6f.l(parcel, 5, this.e);
        q6f.b(parcel, 6, this.f);
        q6f.l(parcel, 7, this.h);
        q6f.b(parcel, 8, this.n);
        q6f.s(parcel, r);
    }
}
