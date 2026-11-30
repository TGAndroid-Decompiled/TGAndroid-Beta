package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d4e extends c4 {
    public static final Parcelable.Creator<d4e> CREATOR = new exd((byte) 27);
    public final int a;
    public final nge b;

    public d4e(int i, nge ngeVar) {
        this.a = i;
        this.b = ngeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
