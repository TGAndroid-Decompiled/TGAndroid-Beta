package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k8c extends c4 {
    public static final Parcelable.Creator<k8c> CREATOR = new egd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = this.a;
        w4f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        w4f.l(parcel, 2, this.b);
        w4f.l(parcel, 3, this.c);
        w4f.s(parcel, r);
    }
}
