package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r8e extends c4 {
    public static final Parcelable.Creator<r8e> CREATOR = new u2e((byte) 24);
    public final int a;
    public final n2e b;

    public r8e(int i, n2e n2eVar) {
        this.a = i;
        this.b = n2eVar;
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
