package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class be1 extends c4 {
    public static final Parcelable.Creator<be1> CREATOR = new a1e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.l(parcel, 2, this.b);
        w4f.l(parcel, 3, this.c);
        int i2 = this.d;
        w4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        w4f.k(parcel, 5, this.e, i);
        w4f.s(parcel, r);
    }
}
