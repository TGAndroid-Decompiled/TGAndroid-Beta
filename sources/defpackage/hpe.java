package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hpe extends c4 {
    public static final Parcelable.Creator<hpe> CREATOR = new fce((byte) 18);
    public final int a;

    public hpe(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.s(parcel, r);
    }
}
