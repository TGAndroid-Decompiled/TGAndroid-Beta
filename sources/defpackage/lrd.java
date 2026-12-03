package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lrd extends c4 {
    public static final Parcelable.Creator<lrd> CREATOR = new rrd((byte) 0);
    public final int a;

    public lrd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.s(parcel, r);
    }
}
