package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ro7 extends c4 {
    public static final Parcelable.Creator<ro7> CREATOR = new fkd((byte) 5);
    public final int a;
    public final boolean b;

    public ro7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        ucf.s(parcel, r);
    }
}
