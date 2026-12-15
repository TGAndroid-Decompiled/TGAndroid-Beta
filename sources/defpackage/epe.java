package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class epe extends c4 {
    public static final Parcelable.Creator<epe> CREATOR = new jee((byte) 14);
    public final int a;
    public final iud b;

    public epe(int i, iud iudVar) {
        this.a = i;
        this.b = iudVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 3, this.b, i);
        o9f.s(parcel, r);
    }
}
