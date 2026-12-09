package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v4e extends c4 {
    public static final Parcelable.Creator<v4e> CREATOR = new n3e((byte) 3);
    public final int a;
    public final nmd b;

    public v4e(int i, nmd nmdVar) {
        this.a = i;
        this.b = nmdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.k(parcel, 3, this.b, i);
        r7f.s(parcel, r);
    }
}
