package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class re1 extends c4 {
    public static final Parcelable.Creator<re1> CREATOR = new urg((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.l(parcel, 2, this.b);
        wwh.l(parcel, 3, this.c);
        int i2 = this.d;
        wwh.q(parcel, 4, 4);
        parcel.writeInt(i2);
        wwh.k(parcel, 5, this.e, i);
        wwh.s(parcel, r);
    }
}
