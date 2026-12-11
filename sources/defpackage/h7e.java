package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h7e extends c4 {
    public static final Parcelable.Creator<h7e> CREATOR = new g3e((byte) 12);
    public final int a;
    public final boolean b;

    public h7e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        i7f.s(parcel, r);
    }
}
