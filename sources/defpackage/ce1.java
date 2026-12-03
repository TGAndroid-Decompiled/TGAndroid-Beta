package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class ce1 extends c4 {
    public static final Parcelable.Creator<ce1> CREATOR = new z0e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.l(parcel, 2, this.b);
        v4f.l(parcel, 3, this.c);
        int i2 = this.d;
        v4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        v4f.k(parcel, 5, this.e, i);
        v4f.s(parcel, r);
    }
}
