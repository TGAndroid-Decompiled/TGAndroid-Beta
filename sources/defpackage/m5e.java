package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class m5e extends c4 {
    public static final Parcelable.Creator<m5e> CREATOR = new u2e((byte) 10);
    public final int a;
    public final boolean b;

    public m5e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u6f.s(parcel, r);
    }
}
