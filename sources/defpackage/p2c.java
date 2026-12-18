package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class p2c extends c4 {
    public static final Parcelable.Creator<p2c> CREATOR = new ird((byte) 0);
    public final int a;
    public List b;

    public p2c(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.p(parcel, 2, this.b);
        hkf.s(parcel, r);
    }
}
