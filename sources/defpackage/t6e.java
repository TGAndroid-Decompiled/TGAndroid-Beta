package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t6e extends c4 {
    public static final Parcelable.Creator<t6e> CREATOR = new q6e((byte) 11);
    public final int a;

    public t6e(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.s(parcel, r);
    }
}
