package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class et7 extends c4 {
    public static final Parcelable.Creator<et7> CREATOR = new k97((byte) 29);
    public final boolean a;
    public final int b;

    public et7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.s(parcel, r);
    }
}
