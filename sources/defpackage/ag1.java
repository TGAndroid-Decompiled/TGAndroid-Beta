package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class ag1 extends c4 {
    public static final Parcelable.Creator<ag1> CREATOR = new n1g((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.l(parcel, 2, this.b);
        g6h.l(parcel, 3, this.c);
        int i2 = this.d;
        g6h.q(parcel, 4, 4);
        parcel.writeInt(i2);
        g6h.k(parcel, 5, this.e, i);
        g6h.s(parcel, r);
    }
}
