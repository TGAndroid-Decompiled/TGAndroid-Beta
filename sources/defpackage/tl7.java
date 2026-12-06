package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tl7 extends c4 {
    public static final Parcelable.Creator<tl7> CREATOR = new eed((byte) 5);
    public final int a;
    public final boolean b;

    public tl7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u6f.s(parcel, r);
    }
}
