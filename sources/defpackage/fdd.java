package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fdd extends c4 {
    public static final Parcelable.Creator<fdd> CREATOR = new kbd((byte) 11);
    public final int a;
    public final sdd b;

    public fdd(int i, sdd sddVar) {
        this.a = i;
        this.b = sddVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.k(parcel, 2, this.b, i);
        x3f.s(parcel, r);
    }
}
