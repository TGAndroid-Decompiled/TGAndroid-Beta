package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class ce1 extends c4 {
    public static final Parcelable.Creator<ce1> CREATOR = new rxd((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.l(parcel, 2, this.b);
        m1f.l(parcel, 3, this.c);
        int i2 = this.d;
        m1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        m1f.k(parcel, 5, this.e, i);
        m1f.s(parcel, r);
    }
}
