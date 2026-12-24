package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qn2 extends c4 {
    public static final Parcelable.Creator<qn2> CREATOR = new g61((byte) 9);
    public final boolean a;

    public qn2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.s(parcel, r);
    }
}
