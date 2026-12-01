package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a7e extends c4 {
    public static final Parcelable.Creator<a7e> CREATOR = new a0e((byte) 27);
    public final int a;
    public final jje b;

    public a7e(int i, jje jjeVar) {
        this.a = i;
        this.b = jjeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.s(parcel, r);
    }
}
