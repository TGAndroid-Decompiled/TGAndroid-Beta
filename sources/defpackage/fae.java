package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fae extends c4 {
    public static final Parcelable.Creator<fae> CREATOR = new g3e((byte) 27);
    public final int a;
    public final nme b;

    public fae(int i, nme nmeVar) {
        this.a = i;
        this.b = nmeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.k(parcel, 3, this.b, i);
        i7f.s(parcel, r);
    }
}
