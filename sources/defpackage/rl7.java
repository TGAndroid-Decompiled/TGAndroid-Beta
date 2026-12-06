package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rl7 extends c4 {
    public static final Parcelable.Creator<rl7> CREATOR = new a27((byte) 29);
    public final boolean a;
    public final int b;

    public rl7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u6f.s(parcel, r);
    }
}
