package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ll7 extends c4 {
    public static final Parcelable.Creator<ll7> CREATOR = new u17((byte) 29);
    public final boolean a;
    public final int b;

    public ll7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q6f.s(parcel, r);
    }
}
