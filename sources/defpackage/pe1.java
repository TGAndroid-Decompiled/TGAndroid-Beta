package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class pe1 extends c4 {
    public static final Parcelable.Creator<pe1> CREATOR = new i5e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.l(parcel, 2, this.b);
        m9f.l(parcel, 3, this.c);
        int i2 = this.d;
        m9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        m9f.k(parcel, 5, this.e, i);
        m9f.s(parcel, r);
    }
}
