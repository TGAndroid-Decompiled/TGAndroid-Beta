package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hne extends c4 {
    public static final Parcelable.Creator<hne> CREATOR = new mce((byte) 14);
    public final int a;
    public final lsd b;

    public hne(int i, lsd lsdVar) {
        this.a = i;
        this.b = lsdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.k(parcel, 3, this.b, i);
        r7f.s(parcel, r);
    }
}
