package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class na8 extends c4 {
    public static final Parcelable.Creator<na8> CREATOR = new qkd((byte) 4);
    public String a;
    public pe1 b;
    public UserAddress c;
    public vb8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.k(parcel, 2, this.b, i);
        q9f.k(parcel, 3, this.c, i);
        q9f.k(parcel, 4, this.d, i);
        q9f.l(parcel, 5, this.e);
        q9f.b(parcel, 6, this.f);
        q9f.l(parcel, 7, this.h);
        q9f.b(parcel, 8, this.n);
        q9f.s(parcel, r);
    }
}
