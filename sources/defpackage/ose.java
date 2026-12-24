package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ose extends c4 {
    public static final Parcelable.Creator<ose> CREATOR = new uhe((byte) 14);
    public final int a;
    public final txd b;

    public ose(int i, txd txdVar) {
        this.a = i;
        this.b = txdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.k(parcel, 3, this.b, i);
        ucf.s(parcel, r);
    }
}
