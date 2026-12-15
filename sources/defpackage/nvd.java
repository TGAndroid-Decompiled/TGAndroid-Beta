package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nvd extends c4 {
    public static final Parcelable.Creator<nvd> CREATOR = new hpd((byte) 27);
    public final int a;

    public nvd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.s(parcel, r);
    }
}
