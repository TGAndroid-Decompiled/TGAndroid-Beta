package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sne extends c4 {
    public static final Parcelable.Creator<sne> CREATOR = new obe((byte) 17);
    public final int a;
    public final i2e b;

    public sne(int i, i2e i2eVar) {
        this.a = i;
        this.b = i2eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.k(parcel, 3, this.b, i);
        q6f.s(parcel, r);
    }
}
