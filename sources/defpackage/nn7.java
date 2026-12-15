package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nn7 extends c4 {
    public static final Parcelable.Creator<nn7> CREATOR = new tgd((byte) 5);
    public final int a;
    public final boolean b;

    public nn7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o9f.s(parcel, r);
    }
}
