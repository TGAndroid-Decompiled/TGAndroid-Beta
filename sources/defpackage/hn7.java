package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hn7 extends c4 {
    public static final Parcelable.Creator<hn7> CREATOR = new n37((byte) 29);
    public final boolean a;
    public final int b;

    public hn7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9f.s(parcel, r);
    }
}
