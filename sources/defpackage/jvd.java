package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jvd extends c4 {
    public static final Parcelable.Creator<jvd> CREATOR = new pvd((byte) 0);
    public final int a;

    public jvd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.s(parcel, r);
    }
}
