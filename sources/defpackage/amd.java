package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class amd extends c4 {
    public static final Parcelable.Creator<amd> CREATOR = new fkd((byte) 11);
    public final int a;
    public final nmd b;

    public amd(int i, nmd nmdVar) {
        this.a = i;
        this.b = nmdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.k(parcel, 2, this.b, i);
        ucf.s(parcel, r);
    }
}
