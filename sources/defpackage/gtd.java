package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gtd extends c4 {
    public static final Parcelable.Creator<gtd> CREATOR = new mtd((byte) 0);
    public final int a;

    public gtd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.s(parcel, r);
    }
}
