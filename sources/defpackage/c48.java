package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class c48 extends c4 {
    public static final Parcelable.Creator<c48> CREATOR = new vcd((byte) 4);
    public String a;
    public ce1 b;
    public UserAddress c;
    public k58 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.k(parcel, 2, this.b, i);
        m1f.k(parcel, 3, this.c, i);
        m1f.k(parcel, 4, this.d, i);
        m1f.l(parcel, 5, this.e);
        m1f.b(parcel, 6, this.f);
        m1f.l(parcel, 7, this.h);
        m1f.b(parcel, 8, this.n);
        m1f.s(parcel, r);
    }
}
