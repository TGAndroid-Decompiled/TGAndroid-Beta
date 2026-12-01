package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hk7 extends c4 {
    public static final Parcelable.Creator<hk7> CREATOR = new p07((byte) 29);
    public final boolean a;
    public final int b;

    public hk7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.s(parcel, r);
    }
}
