package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o7e extends c4 {
    public static final Parcelable.Creator<o7e> CREATOR = new n3e((byte) 12);
    public final int a;
    public final boolean b;

    public o7e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        r7f.s(parcel, r);
    }
}
