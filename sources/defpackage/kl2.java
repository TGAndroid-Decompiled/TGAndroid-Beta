package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kl2 extends c4 {
    public static final Parcelable.Creator<kl2> CREATOR = new p41((byte) 9);
    public final boolean a;

    public kl2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m9f.s(parcel, r);
    }
}
