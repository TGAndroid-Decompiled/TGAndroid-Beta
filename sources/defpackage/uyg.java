package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uyg extends c4 {
    public static final Parcelable.Creator<uyg> CREATOR = new urg((byte) 27);
    public final int a;
    public final cbh b;

    public uyg(int i, cbh cbhVar) {
        this.a = i;
        this.b = cbhVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 3, this.b, i);
        wwh.s(parcel, r);
    }
}
