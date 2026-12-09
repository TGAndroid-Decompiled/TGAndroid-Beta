package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class me1 extends c4 {
    public static final Parcelable.Creator<me1> CREATOR = new n3e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.l(parcel, 2, this.b);
        r7f.l(parcel, 3, this.c);
        int i2 = this.d;
        r7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        r7f.k(parcel, 5, this.e, i);
        r7f.s(parcel, r);
    }
}
