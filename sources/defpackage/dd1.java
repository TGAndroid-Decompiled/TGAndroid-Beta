package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class dd1 extends c4 {
    public static final Parcelable.Creator<dd1> CREATOR = new exd((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.l(parcel, 2, this.b);
        a1f.l(parcel, 3, this.c);
        int i2 = this.d;
        a1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        a1f.k(parcel, 5, this.e, i);
        a1f.s(parcel, r);
    }
}
