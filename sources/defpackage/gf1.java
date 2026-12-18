package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class gf1 extends c4 {
    public static final Parcelable.Creator<gf1> CREATOR = new rfe((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.l(parcel, 3, this.c);
        int i2 = this.d;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        hkf.k(parcel, 5, this.e, i);
        hkf.s(parcel, r);
    }
}
