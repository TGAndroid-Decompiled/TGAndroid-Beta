package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cmg extends c4 {
    public static final Parcelable.Creator<cmg> CREATOR = new img((byte) 0);
    public final int a;

    public cmg(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.s(parcel, r);
    }
}
