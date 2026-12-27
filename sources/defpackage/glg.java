package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class glg extends c4 {
    public static final Parcelable.Creator<glg> CREATOR = new mag((byte) 14);
    public final int a;
    public final mqf b;

    public glg(int i, mqf mqfVar) {
        this.a = i;
        this.b = mqfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.k(parcel, 3, this.b, i);
        g6h.s(parcel, r);
    }
}
