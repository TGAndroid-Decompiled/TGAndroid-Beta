package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t9e extends c4 {
    public static final Parcelable.Creator<t9e> CREATOR = new u2e((byte) 27);
    public final int a;
    public final cme b;

    public t9e(int i, cme cmeVar) {
        this.a = i;
        this.b = cmeVar;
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
