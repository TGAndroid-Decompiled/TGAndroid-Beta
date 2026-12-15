package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class q6e extends c4 {
    public static final Parcelable.Creator<q6e> CREATOR = new i5e((byte) 3);
    public final int a;
    public final iod b;

    public q6e(int i, iod iodVar) {
        this.a = i;
        this.b = iodVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.s(parcel, r);
    }
}
