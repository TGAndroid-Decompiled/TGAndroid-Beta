package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class e8e extends c4 {
    public static final Parcelable.Creator<e8e> CREATOR = new k6e((byte) 10);
    public final int a;

    public e8e(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.s(parcel, r);
    }
}
