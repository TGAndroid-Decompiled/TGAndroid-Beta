package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mhe extends c4 {
    public static final Parcelable.Creator<mhe> CREATOR = new q6e((byte) 14);
    public final int a;
    public final omd b;

    public mhe(int i, omd omdVar) {
        this.a = i;
        this.b = omdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.k(parcel, 3, this.b, i);
        m1f.s(parcel, r);
    }
}
