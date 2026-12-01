package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class pd1 extends c4 {
    public static final Parcelable.Creator<pd1> CREATOR = new wzd((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.l(parcel, 2, this.b);
        u3f.l(parcel, 3, this.c);
        int i2 = this.d;
        u3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u3f.k(parcel, 5, this.e, i);
        u3f.s(parcel, r);
    }
}
