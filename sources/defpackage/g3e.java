package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g3e extends c4 {
    public static final Parcelable.Creator<g3e> CREATOR = new u2e((byte) 1);
    public final int a;
    public final int b;

    public g3e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u6f.s(parcel, r);
    }
}
