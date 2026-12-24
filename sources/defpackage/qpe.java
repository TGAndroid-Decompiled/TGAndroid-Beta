package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qpe extends c4 {
    public static final Parcelable.Creator<qpe> CREATOR = new hie((byte) 28);
    public final int a;
    public final String b;

    public qpe(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.l(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
