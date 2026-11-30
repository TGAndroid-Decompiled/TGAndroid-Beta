package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class myd extends c4 {
    public static final Parcelable.Creator<myd> CREATOR = new exd((byte) 3);
    public final int a;
    public final fgd b;

    public myd(int i, fgd fgdVar) {
        this.a = i;
        this.b = fgdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
