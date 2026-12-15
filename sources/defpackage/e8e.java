package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class e8e extends c4 {
    public static final Parcelable.Creator<e8e> CREATOR = new m5e((byte) 10);
    public final int a;
    public final boolean b;

    public e8e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q9f.s(parcel, r);
    }
}
