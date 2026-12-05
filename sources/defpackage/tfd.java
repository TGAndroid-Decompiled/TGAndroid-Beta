package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tfd extends c4 {
    public static final Parcelable.Creator<tfd> CREATOR = new ydd((byte) 11);
    public final int a;
    public final hgd b;

    public tfd(int i, hgd hgdVar) {
        this.a = i;
        this.b = hgdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.k(parcel, 2, this.b, i);
        q6f.s(parcel, r);
    }
}
