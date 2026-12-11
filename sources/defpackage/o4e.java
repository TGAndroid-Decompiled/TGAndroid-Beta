package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o4e extends c4 {
    public static final Parcelable.Creator<o4e> CREATOR = new g3e((byte) 3);
    public final int a;
    public final gmd b;

    public o4e(int i, gmd gmdVar) {
        this.a = i;
        this.b = gmdVar;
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
