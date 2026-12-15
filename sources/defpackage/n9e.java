package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class n9e extends c4 {
    public static final Parcelable.Creator<n9e> CREATOR = new m5e((byte) 12);
    public final int a;
    public final boolean b;

    public n9e(int i, boolean z) {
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
