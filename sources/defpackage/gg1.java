package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class gg1 extends c4 {
    public static final Parcelable.Creator<gg1> CREATOR = new hie((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.l(parcel, 2, this.b);
        umf.l(parcel, 3, this.c);
        int i2 = this.d;
        umf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        umf.k(parcel, 5, this.e, i);
        umf.s(parcel, r);
    }
}
