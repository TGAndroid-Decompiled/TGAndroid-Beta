package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rje extends c4 {
    public static final Parcelable.Creator<rje> CREATOR = new yge((byte) 10);
    public final int a;
    public final boolean b;

    public rje(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        nlf.s(parcel, r);
    }
}
