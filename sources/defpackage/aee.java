package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class aee extends c4 {
    public static final Parcelable.Creator<aee> CREATOR = new xde((byte) 11);
    public final int a;

    public aee(int i) {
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
