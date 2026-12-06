package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class he1 extends c4 {
    public static final Parcelable.Creator<he1> CREATOR = new u2e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.l(parcel, 2, this.b);
        u6f.l(parcel, 3, this.c);
        int i2 = this.d;
        u6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u6f.k(parcel, 5, this.e, i);
        u6f.s(parcel, r);
    }
}
