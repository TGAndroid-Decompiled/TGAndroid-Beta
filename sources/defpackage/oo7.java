package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oo7 extends c4 {
    public static final Parcelable.Creator<oo7> CREATOR = new y47((byte) 29);
    public final boolean a;
    public final int b;

    public oo7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.s(parcel, r);
    }
}
