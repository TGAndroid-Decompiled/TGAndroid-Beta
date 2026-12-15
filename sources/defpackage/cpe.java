package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cpe extends c4 {
    public static final Parcelable.Creator<cpe> CREATOR = new hee((byte) 14);
    public final int a;
    public final gud b;

    public cpe(int i, gud gudVar) {
        this.a = i;
        this.b = gudVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.s(parcel, r);
    }
}
