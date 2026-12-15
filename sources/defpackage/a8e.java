package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a8e extends c4 {
    public static final Parcelable.Creator<a8e> CREATOR = new i5e((byte) 10);
    public final int a;
    public final boolean b;

    public a8e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m9f.s(parcel, r);
    }
}
