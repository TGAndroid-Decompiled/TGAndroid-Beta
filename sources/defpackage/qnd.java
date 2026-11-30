package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qnd extends c4 {
    public static final Parcelable.Creator<qnd> CREATOR = new wnd((byte) 0);
    public final int a;

    public qnd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.s(parcel, r);
    }
}
