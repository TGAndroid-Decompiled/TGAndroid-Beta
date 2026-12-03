package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k8c extends c4 {
    public static final Parcelable.Creator<k8c> CREATOR = new dgd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        v4f.l(parcel, 2, this.b);
        v4f.l(parcel, 3, this.c);
        v4f.s(parcel, r);
    }
}
