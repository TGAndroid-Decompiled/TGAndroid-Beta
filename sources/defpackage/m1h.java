package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class m1h extends c4 {
    public static final Parcelable.Creator<m1h> CREATOR = new pvg((byte) 24);
    public final int a;
    public final ivg b;

    public m1h(int i, ivg ivgVar) {
        this.a = i;
        this.b = ivgVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 3, this.b, i);
        n0i.s(parcel, r);
    }
}
