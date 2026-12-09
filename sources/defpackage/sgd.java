package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sgd extends c4 {
    public static final Parcelable.Creator<sgd> CREATOR = new xed((byte) 11);
    public final int a;
    public final ghd b;

    public sgd(int i, ghd ghdVar) {
        this.a = i;
        this.b = ghdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.k(parcel, 2, this.b, i);
        r7f.s(parcel, r);
    }
}
