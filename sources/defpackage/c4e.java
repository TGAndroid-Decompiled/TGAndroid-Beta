package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c4e extends c4 {
    public static final Parcelable.Creator<c4e> CREATOR = new u2e((byte) 3);
    public final int a;
    public final uld b;

    public c4e(int i, uld uldVar) {
        this.a = i;
        this.b = uldVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.k(parcel, 3, this.b, i);
        u6f.s(parcel, r);
    }
}
