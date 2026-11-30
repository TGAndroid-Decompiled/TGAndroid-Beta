package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cke extends c4 {
    public static final Parcelable.Creator<cke> CREATOR = new w7e((byte) 17);
    public final int a;
    public final qyd b;

    public cke(int i, qyd qydVar) {
        this.a = i;
        this.b = qydVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.s(parcel, r);
    }
}
