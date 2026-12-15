package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oid extends c4 {
    public static final Parcelable.Creator<oid> CREATOR = new tgd((byte) 11);
    public final int a;
    public final djd b;

    public oid(int i, djd djdVar) {
        this.a = i;
        this.b = djdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 2, this.b, i);
        o9f.s(parcel, r);
    }
}
