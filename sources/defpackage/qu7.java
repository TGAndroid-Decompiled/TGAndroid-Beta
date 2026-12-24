package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qu7 extends c4 {
    public static final Parcelable.Creator<qu7> CREATOR = new wa7((byte) 29);
    public final boolean a;
    public final int b;

    public qu7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.s(parcel, r);
    }
}
