package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fi7 extends c4 {
    public static final Parcelable.Creator<fi7> CREATOR = new p8d((byte) 5);
    public final int a;
    public final boolean b;

    public fi7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        a1f.s(parcel, r);
    }
}
