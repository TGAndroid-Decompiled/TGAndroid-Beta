package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kre extends c4 {
    public static final Parcelable.Creator<kre> CREATOR = new hee((byte) 18);
    public final int a;

    public kre(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.s(parcel, r);
    }
}
