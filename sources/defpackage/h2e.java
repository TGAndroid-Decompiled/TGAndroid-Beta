package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h2e extends c4 {
    public static final Parcelable.Creator<h2e> CREATOR = new z0e((byte) 3);
    public final int a;
    public final zjd b;

    public h2e(int i, zjd zjdVar) {
        this.a = i;
        this.b = zjdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 3, this.b, i);
        v4f.s(parcel, r);
    }
}
